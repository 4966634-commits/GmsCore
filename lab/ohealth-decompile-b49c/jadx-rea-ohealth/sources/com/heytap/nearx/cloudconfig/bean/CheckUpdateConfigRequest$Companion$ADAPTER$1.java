package com.heytap.nearx.cloudconfig.bean;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.protobuff.wire.FieldEncoding;
import com.heytap.nearx.protobuff.wire.ProtoAdapter;
import com.heytap.nearx.protobuff.wire.a;
import com.oplus.aiunit.vision.bfd;
import com.oplus.aiunit.vision.pup;
import com.oplus.aiunit.vision.w1f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR&\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00100\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0014"}, d2 = {"com/heytap/nearx/cloudconfig/bean/CheckUpdateConfigRequest$Companion$ADAPTER$1", "Lcom/heytap/nearx/protobuff/wire/ProtoAdapter;", "Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigRequest;", "value", "", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigRequest;)I", "Lcom/heytap/nearx/protobuff/wire/a;", "writer", "", "r", "(Lcom/heytap/nearx/protobuff/wire/a;Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigRequest;)V", "Lcom/oplus/aiunit/vision/w1f;", "reader", "q", "(Lcom/oplus/aiunit/vision/w1f;)Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigRequest;", "", "", "Lcom/heytap/nearx/protobuff/wire/ProtoAdapter;", "custom_paramsAdapter", "cloudconfig-proto"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class CheckUpdateConfigRequest$Companion$ADAPTER$1 extends ProtoAdapter<CheckUpdateConfigRequest> {

    /* renamed from: s, reason: from kotlin metadata */
    public final ProtoAdapter<Map<String, String>> custom_paramsAdapter;

    public CheckUpdateConfigRequest$Companion$ADAPTER$1(FieldEncoding fieldEncoding, Class cls) {
        super(fieldEncoding, cls);
        ProtoAdapter<String> protoAdapter = ProtoAdapter.q;
        ProtoAdapter<Map<String, String>> protoAdapterN = ProtoAdapter.n(protoAdapter, protoAdapter);
        Intrinsics.checkExpressionValueIsNotNull(protoAdapterN, "ProtoAdapter.newMapAdapt…ING, ProtoAdapter.STRING)");
        this.custom_paramsAdapter = protoAdapterN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
    @NotNull
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public CheckUpdateConfigRequest d(@NotNull final w1f reader) throws IOException {
        Intrinsics.checkParameterIsNotNull(reader, "reader");
        final ArrayList arrayList = new ArrayList();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = null;
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = null;
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        return new CheckUpdateConfigRequest(arrayList, (String) objectRef.element, (SystemCondition) objectRef2.element, linkedHashMap, pup.a(reader, new Function1<Integer, Object>() { // from class: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigRequest$Companion$ADAPTER$1$decode$unknownFields$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            /* JADX WARN: Type inference failed for: r1v11, types: [T, com.heytap.nearx.cloudconfig.bean.SystemCondition] */
            /* JADX WARN: Type inference failed for: r1v7, types: [T, java.lang.String] */
            @NotNull
            public final Object invoke(int i) throws IOException {
                if (i == 1) {
                    List list = arrayList;
                    CheckUpdateConfigItem checkUpdateConfigItemD = CheckUpdateConfigItem.ADAPTER.d(reader);
                    Intrinsics.checkExpressionValueIsNotNull(checkUpdateConfigItemD, "CheckUpdateConfigItem.ADAPTER.decode(reader)");
                    return Boolean.valueOf(list.add(checkUpdateConfigItemD));
                }
                if (i == 2) {
                    objectRef.element = ProtoAdapter.q.d(reader);
                    return Unit.INSTANCE;
                }
                if (i == 3) {
                    objectRef2.element = SystemCondition.ADAPTER.d(reader);
                    return Unit.INSTANCE;
                }
                if (i != 4) {
                    pup.b(reader, i);
                    return Unit.INSTANCE;
                }
                Map map = linkedHashMap;
                Object objD = this.this$0.custom_paramsAdapter.d(reader);
                Intrinsics.checkExpressionValueIsNotNull(objD, "custom_paramsAdapter.decode(reader)");
                map.putAll((Map) objD);
                return Unit.INSTANCE;
            }
        }));
    }

    @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public void f(@NotNull a writer, @NotNull CheckUpdateConfigRequest value) throws IOException {
        Intrinsics.checkParameterIsNotNull(writer, "writer");
        Intrinsics.checkParameterIsNotNull(value, "value");
        CheckUpdateConfigItem.ADAPTER.a().j(writer, 1, value.getItem_list());
        ProtoAdapter.q.j(writer, 2, value.getProduct_id());
        SystemCondition.ADAPTER.j(writer, 3, value.getSystem_condition());
        this.custom_paramsAdapter.j(writer, 4, value.getCustom_params());
        writer.k(value.unknownFields());
    }

    @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public int k(@NotNull CheckUpdateConfigRequest value) {
        Intrinsics.checkParameterIsNotNull(value, "value");
        int iL = CheckUpdateConfigItem.ADAPTER.a().l(1, value.getItem_list()) + ProtoAdapter.q.l(2, value.getProduct_id()) + SystemCondition.ADAPTER.l(3, value.getSystem_condition()) + this.custom_paramsAdapter.l(4, value.getCustom_params());
        ByteString byteStringUnknownFields = value.unknownFields();
        Intrinsics.checkExpressionValueIsNotNull(byteStringUnknownFields, "value.unknownFields()");
        return iL + bfd.b(byteStringUnknownFields);
    }
}
