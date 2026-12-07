package com.oplus.aiunit.vision;

import android.os.SystemClock;
import androidx.compose.runtime.internal.StabilityInferred;
import com.heytap.sporthealth.blib.Consistents;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/oplus/aiunit/vision/a66;", "", "<init>", "()V", "", "", "cellMap", "sportMode", "", "nowElapsedMs", "", "e", "(Ljava/util/Map;IJ)V", "typeValue", "", "d", "(I)Ljava/lang/String;", "b", "Ljava/lang/String;", "lastSignature", "c", "J", "lastLogElapsedMs", "sport_cast_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class a66 {

    /* renamed from: c, reason: from kotlin metadata */
    public static volatile long lastLogElapsedMs;

    @NotNull
    public static final a66 a = new a66();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static volatile String lastSignature = "";
    public static final int d = 8;

    public static /* synthetic */ void f(a66 a66Var, Map map, int i, long j, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            j = SystemClock.elapsedRealtime();
        }
        a66Var.e(map, i, j);
    }

    public static final boolean g(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((Number) it.getValue()).intValue() == Integer.MIN_VALUE;
    }

    public static final int h(Map.Entry it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((Number) it.getKey()).intValue();
    }

    public static final CharSequence i(int i) {
        return a.d(i);
    }

    public final String d(int typeValue) {
        ScreenMirrorSportProto.DataType dataTypeForNumber = ScreenMirrorSportProto.DataType.forNumber(typeValue);
        if (dataTypeForNumber == null || dataTypeForNumber == ScreenMirrorSportProto.DataType.UNRECOGNIZED) {
            return "UNKNOWN(" + typeValue + ")";
        }
        return dataTypeForNumber.name() + "(" + typeValue + ")";
    }

    public final void e(@NotNull Map<Integer, Integer> cellMap, int sportMode, long nowElapsedMs) {
        Intrinsics.checkNotNullParameter(cellMap, "cellMap");
        List list = SequencesKt.toList(SequencesKt.sorted(SequencesKt.map(SequencesKt.filter(MapsKt.asSequence(cellMap), new Function1() { // from class: com.oplus.aiunit.vision.x56
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(a66.g((Map.Entry) obj));
            }
        }), new Function1() { // from class: com.oplus.aiunit.vision.y56
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(a66.h((Map.Entry) obj));
            }
        })));
        if (list.isEmpty()) {
            lastSignature = "";
            return;
        }
        List list2 = list;
        String strJoinToString$default = CollectionsKt.joinToString$default(list2, Consistents.CONTACT_DOS, null, null, 0, null, null, 62, null);
        if (!Intrinsics.areEqual(strJoinToString$default, lastSignature) || nowElapsedMs - lastLogElapsedMs >= 30000) {
            lastSignature = strJoinToString$default;
            lastLogElapsedMs = nowElapsedMs;
            f2b.o("SportCast", "[1.7] watch DataCell INT_MIN (unsupported) sportMode=" + sportMode + " types=[" + CollectionsKt.joinToString$default(list2, null, null, null, 0, null, new Function1() { // from class: com.oplus.aiunit.vision.z56
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return a66.i(((Integer) obj).intValue());
                }
            }, 31, null) + "]");
        }
    }
}
