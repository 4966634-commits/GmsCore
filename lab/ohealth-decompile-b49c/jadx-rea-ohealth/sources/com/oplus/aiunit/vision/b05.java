package com.oplus.aiunit.vision;

import android.app.Application;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/oplus/aiunit/vision/b05;", "", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class b05 {

    @NotNull
    public static final b05 a = new b05();

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/b05$a;", "Lcom/oplus/aiunit/vision/rr9;", "<init>", "()V", "Ljava/lang/Thread;", "thread", "", "throwable", "", "c", "(Ljava/lang/Thread;Ljava/lang/Throwable;)Z", "", "b", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/mrn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/mrn;", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a implements rr9 {
        @Override // com.oplus.aiunit.vision.rr9
        @Nullable
        public mrn a() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.rr9
        @NotNull
        public String b() {
            return "1.1.9.32";
        }

        @Override // com.oplus.aiunit.vision.rr9
        public boolean c(@NotNull Thread thread, @NotNull Throwable throwable) {
            Intrinsics.checkNotNullParameter(thread, "thread");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            String strB = eao.a.b(throwable);
            if (strB != null) {
                return StringsKt.contains$default((CharSequence) strB, (CharSequence) "com.heytap.webview.extension", false, 2, (Object) null);
            }
            return false;
        }
    }

    public final void a() {
        Application applicationA = wfp.a.a();
        if (applicationA != null) {
            rpn.a(applicationA, 30390L).c(new a());
        }
    }
}
