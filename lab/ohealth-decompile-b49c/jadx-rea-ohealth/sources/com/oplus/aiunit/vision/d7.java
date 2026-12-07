package com.oplus.aiunit.vision;

import android.util.Property;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.c7;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00010\u0001*\u0004\b\u0001\u0010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004B\u0015\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00028\u00012\u0006\u0010\t\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\f\u001a\u00028\u0001H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/d7;", "Lcom/oplus/aiunit/vision/c7;", ExifInterface.GPS_DIRECTION_TRUE, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Landroid/util/Property;", "Ljava/lang/Class;", "type", "<init>", "(Ljava/lang/Class;)V", "parameter", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/c7;)Ljava/lang/Object;", "value", "", "b", "(Lcom/oplus/aiunit/vision/c7;Ljava/lang/Object;)V", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public abstract class d7<T extends c7<V>, V> extends Property<T, V> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d7(@NotNull Class<V> type) {
        super(type, "Parameter");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // android.util.Property
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final V get(@NotNull T parameter) {
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        return (V) parameter.h();
    }

    @Override // android.util.Property
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void set(@NotNull T parameter, V value) {
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        if (Intrinsics.areEqual(parameter.h(), value)) {
            return;
        }
        parameter.j(value);
    }
}
