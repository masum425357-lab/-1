package com.masum.screenreader;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;

public class TextEditorActivity extends Activity {
    public static final String EXTRA_TEXT = "text";
    public static final String EXTRA_RECEIVER = "receiver";

    private EditText editor;
    private ResultReceiver receiver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_text_editor);

        editor = findViewById(R.id.editor_text);
        receiver = getIntent().getParcelableExtra(EXTRA_RECEIVER);
        String initialText = getIntent().getStringExtra(EXTRA_TEXT);
        editor.setText(initialText == null ? "" : initialText);
        editor.setSelection(editor.getText().length());

        findViewById(R.id.previous_character).setOnClickListener(v -> moveByCharacter(false));
        findViewById(R.id.next_character).setOnClickListener(v -> moveByCharacter(true));
        findViewById(R.id.previous_word).setOnClickListener(v -> moveByWord(false));
        findViewById(R.id.next_word).setOnClickListener(v -> moveByWord(true));
        findViewById(R.id.read_all).setOnClickListener(v -> readAll());
        findViewById(R.id.select_all).setOnClickListener(v -> selectAll());
        findViewById(R.id.copy_text).setOnClickListener(v -> copySelection(false));
        findViewById(R.id.cut_text).setOnClickListener(v -> copySelection(true));
        findViewById(R.id.paste_text).setOnClickListener(v -> pasteText());
        findViewById(R.id.apply_text).setOnClickListener(v -> applyText());
        findViewById(R.id.cancel_edit).setOnClickListener(v -> finish());
    }

    private void moveByCharacter(boolean forward) {
        String text = editor.getText().toString();
        int position = editor.getSelectionStart();
        if (position < 0) {
            position = text.length();
        }
        position = Math.max(0, Math.min(text.length(), position + (forward ? 1 : -1)));
        editor.setSelection(position);
        announceCharacterAt(position);
    }

    private void moveByWord(boolean forward) {
        String text = editor.getText().toString();
        int position = editor.getSelectionStart();
        if (position < 0) {
            position = text.length();
        }
        int target = forward ? nextWord(text, position) : previousWord(text, position);
        editor.setSelection(target);
        announceWordAt(target);
    }

    private int previousWord(String text, int position) {
        int index = Math.max(0, Math.min(position, text.length()));
        while (index > 0 && Character.isWhitespace(text.charAt(index - 1))) {
            index--;
        }
        while (index > 0 && !Character.isWhitespace(text.charAt(index - 1))) {
            index--;
        }
        return index;
    }

    private int nextWord(String text, int position) {
        int index = Math.max(0, Math.min(position, text.length()));
        while (index < text.length() && !Character.isWhitespace(text.charAt(index))) {
            index++;
        }
        while (index < text.length() && Character.isWhitespace(text.charAt(index))) {
            index++;
        }
        return index;
    }

    private void announceCharacterAt(int position) {
        String text = editor.getText().toString();
        if (text.isEmpty()) {
            announce("খালি");
            return;
        }
        if (position >= text.length()) {
            announce("লেখার শেষ");
            return;
        }
        char value = text.charAt(position);
        announce(Character.isWhitespace(value) ? "স্পেস" : String.valueOf(value));
    }

    private void announceWordAt(int position) {
        String text = editor.getText().toString();
        if (text.trim().isEmpty()) {
            announce("খালি");
            return;
        }
        int start = previousWord(text, position);
        int end = nextWord(text, start);
        if (start >= end) {
            announce("শব্দ পাওয়া যায়নি");
            return;
        }
        announce(text.substring(start, end).trim());
    }

    private void readAll() {
        String text = editor.getText().toString();
        announce(text.trim().isEmpty() ? "লেখা খালি" : text);
    }

    private void selectAll() {
        editor.selectAll();
        announce("সব লেখা নির্বাচিত");
    }

    private void copySelection(boolean cut) {
        int start = editor.getSelectionStart();
        int end = editor.getSelectionEnd();
        if (start < 0 || end < 0 || start == end) {
            announce("আগে লেখা নির্বাচন করুন");
            return;
        }
        int from = Math.min(start, end);
        int to = Math.max(start, end);
        String selected = editor.getText().toString().substring(from, to);
        ClipboardManager clipboard =
                (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        if (clipboard == null) {
            announce("কপি করা যায়নি");
            return;
        }
        clipboard.setPrimaryClip(ClipData.newPlainText("text", selected));
        if (cut) {
            editor.getText().delete(from, to);
            editor.setSelection(from);
            announce("কাটা হয়েছে");
        } else {
            announce("কপি হয়েছে");
        }
    }

    private void pasteText() {
        ClipboardManager clipboard =
                (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        if (clipboard == null || !clipboard.hasPrimaryClip()
                || clipboard.getPrimaryClip() == null
                || clipboard.getPrimaryClip().getItemCount() == 0) {
            announce("ক্লিপবোর্ডে কিছু নেই");
            return;
        }
        CharSequence pasted = clipboard.getPrimaryClip().getItemAt(0).coerceToText(this);
        if (TextUtils.isEmpty(pasted)) {
            announce("পেস্ট করার লেখা নেই");
            return;
        }
        int start = Math.max(0, editor.getSelectionStart());
        int end = Math.max(0, editor.getSelectionEnd());
        int from = Math.min(start, end);
        int to = Math.max(start, end);
        editor.getText().replace(from, to, pasted.toString());
        editor.setSelection(from + pasted.length());
        announce("পেস্ট হয়েছে");
    }

    private void applyText() {
        if (receiver != null) {
            Bundle result = new Bundle();
            result.putString(EXTRA_TEXT, editor.getText().toString());
            receiver.send(RESULT_OK, result);
        }
        finish();
    }

    private void announce(String message) {
        editor.announceForAccessibility(message);
    }
}
