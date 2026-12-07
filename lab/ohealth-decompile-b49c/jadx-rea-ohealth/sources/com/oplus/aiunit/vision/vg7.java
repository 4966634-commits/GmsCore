package com.oplus.aiunit.vision;

import com.google.protobuf.InvalidProtocolBufferException;
import com.heytap.databaseengine.model.metric.MetricData;
import com.heytap.sportwatch.proto.RecommendProto;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\u00118\u0006X\u0086D¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u00118\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/vg7;", "", "<init>", "()V", "", "data", "Lcom/heytap/sportwatch/proto/RecommendProto$FatMaxList;", "c", "([B)Lcom/heytap/sportwatch/proto/RecommendProto$FatMaxList;", "list", "", "ssoid", "dataClient", "", "Lcom/heytap/databaseengine/model/metric/MetricData;", "f", "(Lcom/heytap/sportwatch/proto/RecommendProto$FatMaxList;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "", "b", "I", "e", "()I", "serviceId", "d", "commandId", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class vg7 {

    @NotNull
    public static final vg7 a = new vg7();

    /* renamed from: b, reason: from kotlin metadata */
    public static final int serviceId = 4;

    /* renamed from: c, reason: from kotlin metadata */
    public static final int commandId = 91;

    public static final boolean g(RecommendProto.FatMaxItem fatMaxItem) {
        int fatMaxHr = fatMaxItem.getFatMaxHr();
        return 40 <= fatMaxHr && fatMaxHr < 221 && fatMaxItem.getTimestamp() > 0;
    }

    public static final MetricData h(String str, String str2, RecommendProto.FatMaxItem fatMaxItem) {
        return new MetricData(str, str2, 1000 * fatMaxItem.getTimestamp(), 1, fatMaxItem.getFatMaxHr());
    }

    @NotNull
    public final RecommendProto.FatMaxList c(@Nullable byte[] data) throws InvalidProtocolBufferException {
        if (data == null) {
            data = new byte[0];
        }
        RecommendProto.FatMaxList from = RecommendProto.FatMaxList.parseFrom(data);
        Intrinsics.checkNotNullExpressionValue(from, "parseFrom(...)");
        return from;
    }

    public final int d() {
        return commandId;
    }

    public final int e() {
        return serviceId;
    }

    @NotNull
    public final List<MetricData> f(@NotNull RecommendProto.FatMaxList list, @NotNull final String ssoid, @NotNull final String dataClient) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(ssoid, "ssoid");
        Intrinsics.checkNotNullParameter(dataClient, "dataClient");
        List<RecommendProto.FatMaxItem> itemsList = list.getItemsList();
        Intrinsics.checkNotNullExpressionValue(itemsList, "getItemsList(...)");
        return SequencesKt.toList(SequencesKt.map(SequencesKt.filter(SequencesKt.take(CollectionsKt.asSequence(itemsList), 60), new Function1() { // from class: com.oplus.aiunit.vision.tg7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(vg7.g((RecommendProto.FatMaxItem) obj));
            }
        }), new Function1() { // from class: com.oplus.aiunit.vision.ug7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vg7.h(ssoid, dataClient, (RecommendProto.FatMaxItem) obj);
            }
        }));
    }
}
