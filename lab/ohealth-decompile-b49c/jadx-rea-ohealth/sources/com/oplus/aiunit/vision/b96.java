package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.edittext.COUIEditText;
import java.nio.charset.StandardCharsets;

/* loaded from: classes2.dex */
public class b96 {

    public class a implements TextWatcher {
        public final /* synthetic */ Activity i;
        public final /* synthetic */ COUIEditText j;

        public a(Activity activity, COUIEditText cOUIEditText) {
            this.i = activity;
            this.j = cOUIEditText;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                return;
            }
            String string = editable.toString();
            byte[] bytes = string.getBytes(StandardCharsets.UTF_8);
            if (bytes.length <= 15) {
                return;
            }
            iin.e(this.i.getString(com.heytap.health.watch.music.R$string.watch_music_playlist_name_length_oversize));
            if (string.codePointCount(0, string.length()) > 15) {
                string = string.substring(0, string.offsetByCodePoints(0, 15));
            }
            int iCodePointCount = string.codePointCount(0, string.length());
            while (bytes.length > 15) {
                string = string.substring(0, string.offsetByCodePoints(0, iCodePointCount));
                bytes = string.getBytes(StandardCharsets.UTF_8);
                iCodePointCount--;
            }
            this.j.setText(string);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    public interface b {
        void W6(DialogInterface dialogInterface, String str);
    }

    public static /* synthetic */ void a(Activity activity, boolean z, COUIEditText cOUIEditText) {
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        if (inputMethodManager == null) {
            return;
        }
        if (!z) {
            inputMethodManager.hideSoftInputFromWindow(cOUIEditText.getWindowToken(), 0);
            return;
        }
        cOUIEditText.setFocusable(true);
        cOUIEditText.setFocusableInTouchMode(true);
        cOUIEditText.requestFocus();
        inputMethodManager.showSoftInput(cOUIEditText, 0);
    }

    public static /* synthetic */ void b(COUIEditText cOUIEditText, Activity activity, b bVar, DialogInterface dialogInterface, int i) {
        c(cOUIEditText, false, activity);
        bVar.W6(dialogInterface, cOUIEditText.getEditableText().toString());
    }

    public static void c(final COUIEditText cOUIEditText, final boolean z, final Activity activity) {
        cOUIEditText.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.a96
            @Override // java.lang.Runnable
            public final void run() {
                b96.a(activity, z, cOUIEditText);
            }
        }, 300L);
    }

    public static void d(final Activity activity, String str, String str2, String str3, String str4, String str5, DialogInterface.OnClickListener onClickListener, @NonNull final b bVar) throws Resources.NotFoundException {
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(activity).inflate(com.heytap.health.watch.music.R$layout.watch_music_edit_dialog_layout, (ViewGroup) null);
        final COUIEditText cOUIEditText = (COUIEditText) frameLayout.findViewById(com.heytap.health.watch.music.R$id.editText);
        cOUIEditText.addTextChangedListener(new a(activity, cOUIEditText));
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(activity);
        cOUIAlertDialogBuilder.setTitle(str).setView(frameLayout).setNegativeButton(str4, onClickListener).setPositiveButton(str5, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.z86
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                b96.b(cOUIEditText, activity, bVar, dialogInterface, i);
            }
        });
        cOUIEditText.setFocusable(true);
        cOUIEditText.setFocusableInTouchMode(true);
        cOUIEditText.setText(str2);
        cOUIEditText.setHint(str3);
        c(cOUIEditText, true, activity);
        cOUIAlertDialogBuilder.show();
    }
}
