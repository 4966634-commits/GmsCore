package androidx.lifecycle;

import android.annotation.SuppressLint;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.vision.j4f;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a1\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a-\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\b\u001a%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/LifecycleOwner;", "lifecycle", "Landroidx/lifecycle/LiveData;", "liveData", "Lcom/oplus/aiunit/vision/j4f;", "toPublisher", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/LiveData;)Lcom/oplus/aiunit/vision/j4f;", "(Landroidx/lifecycle/LiveData;Landroidx/lifecycle/LifecycleOwner;)Lcom/oplus/aiunit/vision/j4f;", "fromPublisher", "(Lcom/oplus/aiunit/vision/j4f;)Landroidx/lifecycle/LiveData;", "toLiveData", "lifecycle-reactivestreams_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "LiveDataReactiveStreams")
/* loaded from: classes5.dex */
public final class LiveDataReactiveStreams {
    @JvmName(name = "fromPublisher")
    @NotNull
    public static final <T> LiveData<T> fromPublisher(@NotNull j4f<T> j4fVar) {
        Intrinsics.checkNotNullParameter(j4fVar, "<this>");
        return new PublisherLiveData(j4fVar);
    }

    @Deprecated(message = "Use the extension method `liveData.toPublisher(lifecycleOwner)` instead.", replaceWith = @ReplaceWith(expression = "liveData.toPublisher(lifecycleOwner)", imports = {"androidx.lifecycle.toPublisher"}))
    @SuppressLint({"LambdaLast"})
    @NotNull
    public static final <T> j4f<T> toPublisher(@NotNull LifecycleOwner lifecycle, @NotNull LiveData<T> liveData) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        return new LiveDataPublisher(lifecycle, liveData);
    }

    @SuppressLint({"LambdaLast"})
    @JvmName(name = "toPublisher")
    @NotNull
    public static final <T> j4f<T> toPublisher(@NotNull LiveData<T> liveData, @NotNull LifecycleOwner lifecycle) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        return new LiveDataPublisher(lifecycle, liveData);
    }
}
