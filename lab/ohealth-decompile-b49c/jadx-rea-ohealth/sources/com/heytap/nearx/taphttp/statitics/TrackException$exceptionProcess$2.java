package com.heytap.nearx.taphttp.statitics;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.mrn;
import com.oplus.aiunit.vision.rr9;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0007\n\u0002\b\u0004*\u0001\u0000\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"com/heytap/nearx/taphttp/statitics/TrackException$exceptionProcess$2$a", "invoke", "()Lcom/heytap/nearx/taphttp/statitics/TrackException$exceptionProcess$2$a;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
/* loaded from: classes8.dex */
final class TrackException$exceptionProcess$2 extends Lambda implements Function0<a> {
    public static final TrackException$exceptionProcess$2 INSTANCE = new TrackException$exceptionProcess$2();

    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/heytap/nearx/taphttp/statitics/TrackException$exceptionProcess$2$a", "Lcom/oplus/aiunit/vision/rr9;", "Ljava/lang/Thread;", "p0", "", "p1", "", "c", "(Ljava/lang/Thread;Ljava/lang/Throwable;)Z", "", "b", "()Ljava/lang/String;", "Lcom/oplus/aiunit/vision/mrn;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Lcom/oplus/aiunit/vision/mrn;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    public static final class a implements rr9 {
        @Override // com.oplus.aiunit.vision.rr9
        @Nullable
        public mrn a() {
            return null;
        }

        @Override // com.oplus.aiunit.vision.rr9
        @NotNull
        public String b() {
            return "3.12.12.236";
        }

        @Override // com.oplus.aiunit.vision.rr9
        public boolean c(@Nullable Thread p0, @Nullable Throwable p1) {
            if (p1 == null) {
                return false;
            }
            StackTraceElement[] stackTrace = p1.getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "p1.stackTrace");
            Iterator it = ArraysKt.filterNotNull(stackTrace).iterator();
            while (it.hasNext()) {
                String className = ((StackTraceElement) it.next()).getClassName();
                if (className != null && (StringsKt.contains$default((CharSequence) className, (CharSequence) "okhttp", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) className, (CharSequence) "httpdns", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) className, (CharSequence) "taphttp", false, 2, (Object) null))) {
                    return true;
                }
            }
            return false;
        }
    }

    public TrackException$exceptionProcess$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final a invoke() {
        return new a();
    }
}
