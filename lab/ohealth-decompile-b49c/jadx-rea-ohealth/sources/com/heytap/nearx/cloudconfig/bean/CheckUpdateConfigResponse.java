package com.heytap.nearx.cloudconfig.bean;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.nearx.protobuff.wire.FieldEncoding;
import com.heytap.nearx.protobuff.wire.Message;
import com.heytap.nearx.protobuff.wire.ProtoAdapter;
import com.heytap.nearx.protobuff.wire.a;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.bfd;
import com.oplus.aiunit.vision.pup;
import com.oplus.aiunit.vision.w1f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u0000 %2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001&BE\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019JK\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b#\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b$\u0010\u001e¨\u0006'"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigResponse;", "Lcom/heytap/nearx/protobuff/wire/Message;", "", "", "error_code", "", "Lcom/heytap/nearx/cloudconfig/bean/UpdateConfigItem;", "item_list", "", "product_id", "product_max_version", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Lokio/ByteString;)V", "newBuilder", "()Ljava/lang/Void;", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;Lokio/ByteString;)Lcom/heytap/nearx/cloudconfig/bean/CheckUpdateConfigResponse;", "Ljava/lang/Integer;", "getError_code", "()Ljava/lang/Integer;", "Ljava/util/List;", "getItem_list", "()Ljava/util/List;", "Ljava/lang/String;", "getProduct_id", "getProduct_max_version", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cloudconfig-proto"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class CheckUpdateConfigResponse extends Message {

    @JvmField
    @NotNull
    public static final ProtoAdapter<CheckUpdateConfigResponse> ADAPTER;

    @Nullable
    private final Integer error_code;

    @NotNull
    private final List<UpdateConfigItem> item_list;

    @Nullable
    private final String product_id;

    @Nullable
    private final Integer product_max_version;

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final Class<?> cls = companion.getClass();
        ADAPTER = new ProtoAdapter<CheckUpdateConfigResponse>(fieldEncoding, cls) { // from class: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse$Companion$ADAPTER$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            @NotNull
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public CheckUpdateConfigResponse d(@NotNull final w1f reader) throws IOException {
                Intrinsics.checkParameterIsNotNull(reader, "reader");
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = null;
                final ArrayList arrayList = new ArrayList();
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = null;
                final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                objectRef3.element = null;
                return new CheckUpdateConfigResponse((Integer) objectRef.element, arrayList, (String) objectRef2.element, (Integer) objectRef3.element, pup.a(reader, new Function1<Integer, Object>() { // from class: com.heytap.nearx.cloudconfig.bean.CheckUpdateConfigResponse$Companion$ADAPTER$1$decode$unknownFields$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    /* JADX WARN: Type inference failed for: r1v11, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v15, types: [T, java.lang.Integer] */
                    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.Integer] */
                    @NotNull
                    public final Object invoke(int i) throws IOException {
                        if (i == 1) {
                            objectRef.element = ProtoAdapter.e.d(reader);
                            return Unit.INSTANCE;
                        }
                        if (i == 2) {
                            List list = arrayList;
                            UpdateConfigItem updateConfigItemD = UpdateConfigItem.ADAPTER.d(reader);
                            Intrinsics.checkExpressionValueIsNotNull(updateConfigItemD, "UpdateConfigItem.ADAPTER.decode(reader)");
                            return Boolean.valueOf(list.add(updateConfigItemD));
                        }
                        if (i == 3) {
                            objectRef2.element = ProtoAdapter.q.d(reader);
                            return Unit.INSTANCE;
                        }
                        if (i != 4) {
                            pup.b(reader, i);
                            return Unit.INSTANCE;
                        }
                        objectRef3.element = ProtoAdapter.e.d(reader);
                        return Unit.INSTANCE;
                    }
                }));
            }

            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            /* renamed from: q, reason: merged with bridge method [inline-methods] */
            public void f(@NotNull a writer, @NotNull CheckUpdateConfigResponse value) throws IOException {
                Intrinsics.checkParameterIsNotNull(writer, "writer");
                Intrinsics.checkParameterIsNotNull(value, "value");
                ProtoAdapter<Integer> protoAdapter = ProtoAdapter.e;
                protoAdapter.j(writer, 1, value.getError_code());
                UpdateConfigItem.ADAPTER.a().j(writer, 2, value.getItem_list());
                ProtoAdapter.q.j(writer, 3, value.getProduct_id());
                protoAdapter.j(writer, 4, value.getProduct_max_version());
                writer.k(value.unknownFields());
            }

            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public int k(@NotNull CheckUpdateConfigResponse value) {
                Intrinsics.checkParameterIsNotNull(value, "value");
                ProtoAdapter<Integer> protoAdapter = ProtoAdapter.e;
                int iL = protoAdapter.l(1, value.getError_code()) + UpdateConfigItem.ADAPTER.a().l(2, value.getItem_list()) + ProtoAdapter.q.l(3, value.getProduct_id()) + protoAdapter.l(4, value.getProduct_max_version());
                ByteString byteStringUnknownFields = value.unknownFields();
                Intrinsics.checkExpressionValueIsNotNull(byteStringUnknownFields, "value.unknownFields()");
                return iL + bfd.b(byteStringUnknownFields);
            }
        };
    }

    public CheckUpdateConfigResponse() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ CheckUpdateConfigResponse copy$default(CheckUpdateConfigResponse checkUpdateConfigResponse, Integer num, List list, String str, Integer num2, ByteString byteString, int i, Object obj) {
        if ((i & 1) != 0) {
            num = checkUpdateConfigResponse.error_code;
        }
        if ((i & 2) != 0) {
            list = checkUpdateConfigResponse.item_list;
        }
        if ((i & 4) != 0) {
            str = checkUpdateConfigResponse.product_id;
        }
        if ((i & 8) != 0) {
            num2 = checkUpdateConfigResponse.product_max_version;
        }
        if ((i & 16) != 0) {
            byteString = checkUpdateConfigResponse.unknownFields();
            Intrinsics.checkExpressionValueIsNotNull(byteString, "this.unknownFields()");
        }
        ByteString byteString2 = byteString;
        String str2 = str;
        return checkUpdateConfigResponse.copy(num, list, str2, num2, byteString2);
    }

    @NotNull
    public final CheckUpdateConfigResponse copy(@Nullable Integer error_code, @NotNull List<UpdateConfigItem> item_list, @Nullable String product_id, @Nullable Integer product_max_version, @NotNull ByteString unknownFields) {
        Intrinsics.checkParameterIsNotNull(item_list, "item_list");
        Intrinsics.checkParameterIsNotNull(unknownFields, "unknownFields");
        return new CheckUpdateConfigResponse(error_code, item_list, product_id, product_max_version, unknownFields);
    }

    public boolean equals(@Nullable Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof CheckUpdateConfigResponse)) {
            return false;
        }
        CheckUpdateConfigResponse checkUpdateConfigResponse = (CheckUpdateConfigResponse) other;
        return Intrinsics.areEqual(unknownFields(), checkUpdateConfigResponse.unknownFields()) && Intrinsics.areEqual(this.error_code, checkUpdateConfigResponse.error_code) && Intrinsics.areEqual(this.item_list, checkUpdateConfigResponse.item_list) && Intrinsics.areEqual(this.product_id, checkUpdateConfigResponse.product_id) && Intrinsics.areEqual(this.product_max_version, checkUpdateConfigResponse.product_max_version);
    }

    @Nullable
    public final Integer getError_code() {
        return this.error_code;
    }

    @NotNull
    public final List<UpdateConfigItem> getItem_list() {
        return this.item_list;
    }

    @Nullable
    public final String getProduct_id() {
        return this.product_id;
    }

    @Nullable
    public final Integer getProduct_max_version() {
        return this.product_max_version;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        Integer num = this.error_code;
        int iHashCode = (((num != null ? num.hashCode() : 0) * 37) + this.item_list.hashCode()) * 37;
        String str = this.product_id;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 37;
        Integer num2 = this.product_max_version;
        int iHashCode3 = iHashCode2 + (num2 != null ? num2.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.heytap.nearx.protobuff.wire.Message
    public /* bridge */ /* synthetic */ Message.a newBuilder() {
        return (Message.a) m4846newBuilder();
    }

    @Override // com.heytap.nearx.protobuff.wire.Message
    @NotNull
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.error_code != null) {
            arrayList.add("error_code=" + this.error_code);
        }
        if (!this.item_list.isEmpty()) {
            arrayList.add("item_list=" + this.item_list);
        }
        if (this.product_id != null) {
            arrayList.add("product_id=" + this.product_id);
        }
        if (this.product_max_version != null) {
            arrayList.add("product_max_version=" + this.product_max_version);
        }
        return CollectionsKt.joinToString$default(arrayList, Consistents.SPLIT_DOS, "CheckUpdateConfigResponse{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ CheckUpdateConfigResponse(Integer num, List list, String str, Integer num2, ByteString byteString, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? ByteString.EMPTY : byteString);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Shouldn't be used in Kotlin")
    @NotNull
    /* renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m4846newBuilder() {
        throw new AssertionError();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckUpdateConfigResponse(@Nullable Integer num, @NotNull List<UpdateConfigItem> item_list, @Nullable String str, @Nullable Integer num2, @NotNull ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.checkParameterIsNotNull(item_list, "item_list");
        Intrinsics.checkParameterIsNotNull(unknownFields, "unknownFields");
        this.error_code = num;
        this.item_list = item_list;
        this.product_id = str;
        this.product_max_version = num2;
    }
}
