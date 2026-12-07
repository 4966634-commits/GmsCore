package com.oplus.aiunit.vision;

import android.util.Log;
import android.webkit.ConsoleMessage;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/rc5;", "Lcom/oplus/aiunit/vision/iq9;", "<init>", "()V", "Landroid/webkit/ConsoleMessage;", "message", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/webkit/ConsoleMessage;)V", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class rc5 implements iq9 {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ConsoleMessage.MessageLevel.values().length];
            try {
                iArr[ConsoleMessage.MessageLevel.LOG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConsoleMessage.MessageLevel.TIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.oplus.aiunit.vision.iq9
    public void a(@NotNull ConsoleMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (ufp.a.a()) {
            String str = "url: " + message.sourceId() + " lineNumber: " + message.lineNumber() + " \n message: " + message.message();
            ConsoleMessage.MessageLevel messageLevel = message.messageLevel();
            int i = messageLevel == null ? -1 : a.$EnumSwitchMapping$0[messageLevel.ordinal()];
            if (i == 1) {
                Log.v("ConsoleMessager", str);
                return;
            }
            if (i == 2) {
                Log.i("ConsoleMessager", str);
                return;
            }
            if (i == 3) {
                Log.d("ConsoleMessager", str);
            } else if (i == 4) {
                Log.e("ConsoleMessager", str);
            } else {
                if (i != 5) {
                    return;
                }
                Log.w("ConsoleMessager", str);
            }
        }
    }
}
