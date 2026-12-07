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

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0018\u0018\u0000 *2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001+B]\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJc\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010\u001bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\"R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001e\u001a\u0004\b&\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b\f\u0010(R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b)\u0010\"¨\u0006,"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/TapManifest;", "Lcom/heytap/nearx/protobuff/wire/Message;", "", "", "artifactId", "", "artifactVersion", "", "Lcom/heytap/nearx/cloudconfig/bean/PluginInfo;", "pluginList", "extInfo", "", "isEnable", "exceptionStateCode", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Lokio/ByteString;)V", "newBuilder", "()Ljava/lang/Void;", "", Vo2MaxRecord.MeasurementMethod.OTHER, "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;Lokio/ByteString;)Lcom/heytap/nearx/cloudconfig/bean/TapManifest;", "Ljava/lang/String;", "getArtifactId", "Ljava/lang/Integer;", "getArtifactVersion", "()Ljava/lang/Integer;", "Ljava/util/List;", "getPluginList", "()Ljava/util/List;", "getExtInfo", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "getExceptionStateCode", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cloudconfig-proto"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class TapManifest extends Message {

    @JvmField
    @NotNull
    public static final ProtoAdapter<TapManifest> ADAPTER;

    @Nullable
    private final String artifactId;

    @Nullable
    private final Integer artifactVersion;

    @Nullable
    private final Integer exceptionStateCode;

    @Nullable
    private final String extInfo;

    @Nullable
    private final Boolean isEnable;

    @NotNull
    private final List<PluginInfo> pluginList;

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final Class<?> cls = companion.getClass();
        ADAPTER = new ProtoAdapter<TapManifest>(fieldEncoding, cls) { // from class: com.heytap.nearx.cloudconfig.bean.TapManifest$Companion$ADAPTER$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            @NotNull
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public TapManifest d(@NotNull final w1f reader) throws IOException {
                Intrinsics.checkParameterIsNotNull(reader, "reader");
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = null;
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = null;
                final ArrayList arrayList = new ArrayList();
                final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                objectRef3.element = null;
                final Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                objectRef4.element = null;
                final Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
                objectRef5.element = null;
                return new TapManifest((String) objectRef.element, (Integer) objectRef2.element, arrayList, (String) objectRef3.element, (Boolean) objectRef4.element, (Integer) objectRef5.element, pup.a(reader, new Function1<Integer, Object>() { // from class: com.heytap.nearx.cloudconfig.bean.TapManifest$Companion$ADAPTER$1$decode$unknownFields$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                        return invoke(num.intValue());
                    }

                    /* JADX WARN: Type inference failed for: r1v15, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v19, types: [T, java.lang.Boolean] */
                    /* JADX WARN: Type inference failed for: r1v23, types: [T, java.lang.Integer] */
                    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v7, types: [T, java.lang.Integer] */
                    @NotNull
                    public final Object invoke(int i) throws IOException {
                        switch (i) {
                            case 1:
                                objectRef.element = ProtoAdapter.q.d(reader);
                                break;
                            case 2:
                                objectRef2.element = ProtoAdapter.e.d(reader);
                                break;
                            case 3:
                                List list = arrayList;
                                PluginInfo pluginInfoD = PluginInfo.ADAPTER.d(reader);
                                Intrinsics.checkExpressionValueIsNotNull(pluginInfoD, "PluginInfo.ADAPTER.decode(reader)");
                                break;
                            case 4:
                                objectRef3.element = ProtoAdapter.q.d(reader);
                                break;
                            case 5:
                                objectRef4.element = ProtoAdapter.d.d(reader);
                                break;
                            case 6:
                                objectRef5.element = ProtoAdapter.e.d(reader);
                                break;
                            default:
                                pup.b(reader, i);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }));
            }

            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            /* renamed from: q, reason: merged with bridge method [inline-methods] */
            public void f(@NotNull a writer, @NotNull TapManifest value) throws IOException {
                Intrinsics.checkParameterIsNotNull(writer, "writer");
                Intrinsics.checkParameterIsNotNull(value, "value");
                ProtoAdapter<String> protoAdapter = ProtoAdapter.q;
                protoAdapter.j(writer, 1, value.getArtifactId());
                ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.e;
                protoAdapter2.j(writer, 2, value.getArtifactVersion());
                PluginInfo.ADAPTER.a().j(writer, 3, value.getPluginList());
                protoAdapter.j(writer, 4, value.getExtInfo());
                ProtoAdapter.d.j(writer, 5, value.getIsEnable());
                protoAdapter2.j(writer, 6, value.getExceptionStateCode());
                writer.k(value.unknownFields());
            }

            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public int k(@NotNull TapManifest value) {
                Intrinsics.checkParameterIsNotNull(value, "value");
                ProtoAdapter<String> protoAdapter = ProtoAdapter.q;
                int iL = protoAdapter.l(1, value.getArtifactId());
                ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.e;
                int iL2 = iL + protoAdapter2.l(2, value.getArtifactVersion()) + PluginInfo.ADAPTER.a().l(3, value.getPluginList()) + protoAdapter.l(4, value.getExtInfo()) + ProtoAdapter.d.l(5, value.getIsEnable()) + protoAdapter2.l(6, value.getExceptionStateCode());
                ByteString byteStringUnknownFields = value.unknownFields();
                Intrinsics.checkExpressionValueIsNotNull(byteStringUnknownFields, "value.unknownFields()");
                return iL2 + bfd.b(byteStringUnknownFields);
            }
        };
    }

    public TapManifest() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ TapManifest copy$default(TapManifest tapManifest, String str, Integer num, List list, String str2, Boolean bool, Integer num2, ByteString byteString, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tapManifest.artifactId;
        }
        if ((i & 2) != 0) {
            num = tapManifest.artifactVersion;
        }
        if ((i & 4) != 0) {
            list = tapManifest.pluginList;
        }
        if ((i & 8) != 0) {
            str2 = tapManifest.extInfo;
        }
        if ((i & 16) != 0) {
            bool = tapManifest.isEnable;
        }
        if ((i & 32) != 0) {
            num2 = tapManifest.exceptionStateCode;
        }
        if ((i & 64) != 0) {
            byteString = tapManifest.unknownFields();
            Intrinsics.checkExpressionValueIsNotNull(byteString, "this.unknownFields()");
        }
        Integer num3 = num2;
        ByteString byteString2 = byteString;
        Boolean bool2 = bool;
        List list2 = list;
        return tapManifest.copy(str, num, list2, str2, bool2, num3, byteString2);
    }

    @NotNull
    public final TapManifest copy(@Nullable String artifactId, @Nullable Integer artifactVersion, @NotNull List<PluginInfo> pluginList, @Nullable String extInfo, @Nullable Boolean isEnable, @Nullable Integer exceptionStateCode, @NotNull ByteString unknownFields) {
        Intrinsics.checkParameterIsNotNull(pluginList, "pluginList");
        Intrinsics.checkParameterIsNotNull(unknownFields, "unknownFields");
        return new TapManifest(artifactId, artifactVersion, pluginList, extInfo, isEnable, exceptionStateCode, unknownFields);
    }

    public boolean equals(@Nullable Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof TapManifest)) {
            return false;
        }
        TapManifest tapManifest = (TapManifest) other;
        return Intrinsics.areEqual(unknownFields(), tapManifest.unknownFields()) && Intrinsics.areEqual(this.artifactId, tapManifest.artifactId) && Intrinsics.areEqual(this.artifactVersion, tapManifest.artifactVersion) && Intrinsics.areEqual(this.pluginList, tapManifest.pluginList) && Intrinsics.areEqual(this.extInfo, tapManifest.extInfo) && Intrinsics.areEqual(this.isEnable, tapManifest.isEnable) && Intrinsics.areEqual(this.exceptionStateCode, tapManifest.exceptionStateCode);
    }

    @Nullable
    public final String getArtifactId() {
        return this.artifactId;
    }

    @Nullable
    public final Integer getArtifactVersion() {
        return this.artifactVersion;
    }

    @Nullable
    public final Integer getExceptionStateCode() {
        return this.exceptionStateCode;
    }

    @Nullable
    public final String getExtInfo() {
        return this.extInfo;
    }

    @NotNull
    public final List<PluginInfo> getPluginList() {
        return this.pluginList;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        String str = this.artifactId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 37;
        Integer num = this.artifactVersion;
        int iHashCode2 = (((iHashCode + (num != null ? num.hashCode() : 0)) * 37) + this.pluginList.hashCode()) * 37;
        String str2 = this.extInfo;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 37;
        Boolean bool = this.isEnable;
        int iHashCode4 = (iHashCode3 + (bool != null ? bool.hashCode() : 0)) * 37;
        Integer num2 = this.exceptionStateCode;
        int iHashCode5 = iHashCode4 + (num2 != null ? num2.hashCode() : 0);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    @Nullable
    /* renamed from: isEnable, reason: from getter */
    public final Boolean getIsEnable() {
        return this.isEnable;
    }

    @Override // com.heytap.nearx.protobuff.wire.Message
    public /* bridge */ /* synthetic */ Message.a newBuilder() {
        return (Message.a) m4849newBuilder();
    }

    @Override // com.heytap.nearx.protobuff.wire.Message
    @NotNull
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.artifactId != null) {
            arrayList.add("artifactId=" + this.artifactId);
        }
        if (this.artifactVersion != null) {
            arrayList.add("artifactVersion=" + this.artifactVersion);
        }
        if (!this.pluginList.isEmpty()) {
            arrayList.add("pluginList=" + this.pluginList);
        }
        if (this.extInfo != null) {
            arrayList.add("extInfo=" + this.extInfo);
        }
        if (this.isEnable != null) {
            arrayList.add("isEnable=" + this.isEnable);
        }
        if (this.exceptionStateCode != null) {
            arrayList.add("exceptionStateCode=" + this.exceptionStateCode);
        }
        return CollectionsKt.joinToString$default(arrayList, Consistents.SPLIT_DOS, "TapManifest{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ TapManifest(String str, Integer num, List list, String str2, Boolean bool, Integer num2, ByteString byteString, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? CollectionsKt.emptyList() : list, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : bool, (i & 32) != 0 ? null : num2, (i & 64) != 0 ? ByteString.EMPTY : byteString);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Shouldn't be used in Kotlin")
    @NotNull
    /* renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m4849newBuilder() {
        throw new AssertionError();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapManifest(@Nullable String str, @Nullable Integer num, @NotNull List<PluginInfo> pluginList, @Nullable String str2, @Nullable Boolean bool, @Nullable Integer num2, @NotNull ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.checkParameterIsNotNull(pluginList, "pluginList");
        Intrinsics.checkParameterIsNotNull(unknownFields, "unknownFields");
        this.artifactId = str;
        this.artifactVersion = num;
        this.pluginList = pluginList;
        this.extInfo = str2;
        this.isEnable = bool;
        this.exceptionStateCode = num2;
    }
}
