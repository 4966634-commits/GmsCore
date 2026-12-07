package com.oplus.aiunit.vision;

import androidx.compose.runtime.State;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004*\u0001\u0006\u001a@\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00028\u00000\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/i5b;", "Lkotlin/ParameterName;", "name", "frameInfo", "com/oplus/aiunit/vision/e5b$a", "d", "(Lkotlin/jvm/functions/Function1;)Lcom/oplus/aiunit/vision/e5b$a;", "lottie-compose_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class e5b {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001d\u0010\u0004\u001a\u00028\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"com/oplus/aiunit/vision/e5b$a", "Lcom/oplus/aiunit/vision/y5b;", "Lcom/oplus/aiunit/vision/i5b;", "frameInfo", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/i5b;)Ljava/lang/Object;", "lottie-compose_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class a<T> extends y5b<T> {
        public final /* synthetic */ Function1<i5b<T>, T> d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super i5b<T>, ? extends T> function1) {
            this.d = function1;
        }

        @Override // com.oplus.aiunit.vision.y5b
        public T a(@NotNull i5b<T> frameInfo) {
            Intrinsics.checkNotNullParameter(frameInfo, "frameInfo");
            return this.d.invoke(frameInfo);
        }
    }

    public static final <T> Function1<i5b<T>, T> c(State<? extends Function1<? super i5b<T>, ? extends T>> state) {
        return state.getValue();
    }

    public static final <T> a d(Function1<? super i5b<T>, ? extends T> function1) {
        return new a(function1);
    }
}
