package com.heytap.nearx.cloudconfig.bean;

import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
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

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\u0018\u0000 /2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u00010B\u0095\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u009b\u0001\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b\"\u0010\u001eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b&\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b'\u0010\u001eR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b(\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b)\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b*\u0010%R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b+\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b,\u0010\u001eR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b-\u0010%R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010#\u001a\u0004\b.\u0010%¨\u00061"}, d2 = {"Lcom/heytap/nearx/cloudconfig/bean/SystemCondition;", "Lcom/heytap/nearx/protobuff/wire/Message;", "", "", DBTableConstants.DisturbSleep.PACKAGE_NAME, "", "version_code", "build_number", "channel_id", "platform_brand", "platform_os_version", "platform_android_version", "model", "region_code", "adg_model", "preview", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lokio/ByteString;)V", "newBuilder", "()Ljava/lang/Void;", "", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lokio/ByteString;)Lcom/heytap/nearx/cloudconfig/bean/SystemCondition;", "Ljava/lang/String;", "getPackage_name", "Ljava/lang/Integer;", "getVersion_code", "()Ljava/lang/Integer;", "getBuild_number", "getChannel_id", "getPlatform_brand", "getPlatform_os_version", "getPlatform_android_version", "getModel", "getRegion_code", "getAdg_model", "getPreview", "Companion", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cloudconfig-proto"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class SystemCondition extends Message {

    @JvmField
    @NotNull
    public static final ProtoAdapter<SystemCondition> ADAPTER;

    @Nullable
    private final Integer adg_model;

    @Nullable
    private final String build_number;

    @Nullable
    private final String channel_id;

    @Nullable
    private final String model;

    @Nullable
    private final String package_name;

    @Nullable
    private final Integer platform_android_version;

    @Nullable
    private final String platform_brand;

    @Nullable
    private final String platform_os_version;

    @Nullable
    private final Integer preview;

    @Nullable
    private final String region_code;

    @Nullable
    private final Integer version_code;

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        final FieldEncoding fieldEncoding = FieldEncoding.LENGTH_DELIMITED;
        final Class<?> cls = companion.getClass();
        ADAPTER = new ProtoAdapter<SystemCondition>(fieldEncoding, cls) { // from class: com.heytap.nearx.cloudconfig.bean.SystemCondition$Companion$ADAPTER$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            @NotNull
            /* renamed from: p, reason: merged with bridge method [inline-methods] */
            public SystemCondition d(@NotNull final w1f reader) throws IOException {
                Intrinsics.checkParameterIsNotNull(reader, "reader");
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = null;
                final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                objectRef2.element = null;
                final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
                objectRef3.element = null;
                final Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
                objectRef4.element = null;
                final Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
                objectRef5.element = null;
                final Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
                objectRef6.element = null;
                final Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
                objectRef7.element = null;
                final Ref.ObjectRef objectRef8 = new Ref.ObjectRef();
                objectRef8.element = null;
                final Ref.ObjectRef objectRef9 = new Ref.ObjectRef();
                objectRef9.element = null;
                final Ref.ObjectRef objectRef10 = new Ref.ObjectRef();
                objectRef10.element = null;
                final Ref.ObjectRef objectRef11 = new Ref.ObjectRef();
                objectRef11.element = null;
                return new SystemCondition((String) objectRef.element, (Integer) objectRef2.element, (String) objectRef3.element, (String) objectRef4.element, (String) objectRef5.element, (String) objectRef6.element, (Integer) objectRef7.element, (String) objectRef8.element, (String) objectRef9.element, (Integer) objectRef10.element, (Integer) objectRef11.element, pup.a(reader, new Function1<Integer, Unit>() { // from class: com.heytap.nearx.cloudconfig.bean.SystemCondition$Companion$ADAPTER$1$decode$unknownFields$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        invoke(num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Type inference failed for: r1v12, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v15, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v18, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v21, types: [T, java.lang.Integer] */
                    /* JADX WARN: Type inference failed for: r1v24, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v27, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.String] */
                    /* JADX WARN: Type inference failed for: r1v30, types: [T, java.lang.Integer] */
                    /* JADX WARN: Type inference failed for: r1v33, types: [T, java.lang.Integer] */
                    /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.Integer] */
                    /* JADX WARN: Type inference failed for: r1v9, types: [T, java.lang.String] */
                    public final void invoke(int i) {
                        switch (i) {
                            case 1:
                                objectRef.element = ProtoAdapter.q.d(reader);
                                break;
                            case 2:
                                objectRef2.element = ProtoAdapter.e.d(reader);
                                break;
                            case 3:
                                objectRef3.element = ProtoAdapter.q.d(reader);
                                break;
                            case 4:
                                objectRef4.element = ProtoAdapter.q.d(reader);
                                break;
                            case 5:
                                objectRef5.element = ProtoAdapter.q.d(reader);
                                break;
                            case 6:
                                objectRef6.element = ProtoAdapter.q.d(reader);
                                break;
                            case 7:
                                objectRef7.element = ProtoAdapter.e.d(reader);
                                break;
                            case 8:
                                objectRef8.element = ProtoAdapter.q.d(reader);
                                break;
                            case 9:
                                objectRef9.element = ProtoAdapter.q.d(reader);
                                break;
                            case 10:
                                objectRef10.element = ProtoAdapter.e.d(reader);
                                break;
                            case 11:
                                objectRef11.element = ProtoAdapter.e.d(reader);
                                break;
                            default:
                                pup.b(reader, i);
                                break;
                        }
                    }
                }));
            }

            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            /* renamed from: q, reason: merged with bridge method [inline-methods] */
            public void f(@NotNull a writer, @NotNull SystemCondition value) throws IOException {
                Intrinsics.checkParameterIsNotNull(writer, "writer");
                Intrinsics.checkParameterIsNotNull(value, "value");
                ProtoAdapter<String> protoAdapter = ProtoAdapter.q;
                protoAdapter.j(writer, 1, value.getPackage_name());
                ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.e;
                protoAdapter2.j(writer, 2, value.getVersion_code());
                protoAdapter.j(writer, 3, value.getBuild_number());
                protoAdapter.j(writer, 4, value.getChannel_id());
                protoAdapter.j(writer, 5, value.getPlatform_brand());
                protoAdapter.j(writer, 6, value.getPlatform_os_version());
                protoAdapter2.j(writer, 7, value.getPlatform_android_version());
                protoAdapter.j(writer, 8, value.getModel());
                protoAdapter.j(writer, 9, value.getRegion_code());
                protoAdapter2.j(writer, 10, value.getAdg_model());
                protoAdapter2.j(writer, 11, value.getPreview());
                writer.k(value.unknownFields());
            }

            @Override // com.heytap.nearx.protobuff.wire.ProtoAdapter
            /* renamed from: r, reason: merged with bridge method [inline-methods] */
            public int k(@NotNull SystemCondition value) {
                Intrinsics.checkParameterIsNotNull(value, "value");
                ProtoAdapter<String> protoAdapter = ProtoAdapter.q;
                int iL = protoAdapter.l(1, value.getPackage_name());
                ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.e;
                int iL2 = iL + protoAdapter2.l(2, value.getVersion_code()) + protoAdapter.l(3, value.getBuild_number()) + protoAdapter.l(4, value.getChannel_id()) + protoAdapter.l(5, value.getPlatform_brand()) + protoAdapter.l(6, value.getPlatform_os_version()) + protoAdapter2.l(7, value.getPlatform_android_version()) + protoAdapter.l(8, value.getModel()) + protoAdapter.l(9, value.getRegion_code()) + protoAdapter2.l(10, value.getAdg_model()) + protoAdapter2.l(11, value.getPreview());
                ByteString byteStringUnknownFields = value.unknownFields();
                Intrinsics.checkExpressionValueIsNotNull(byteStringUnknownFields, "value.unknownFields()");
                return iL2 + bfd.b(byteStringUnknownFields);
            }
        };
    }

    public SystemCondition() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public static /* synthetic */ SystemCondition copy$default(SystemCondition systemCondition, String str, Integer num, String str2, String str3, String str4, String str5, Integer num2, String str6, String str7, Integer num3, Integer num4, ByteString byteString, int i, Object obj) {
        if ((i & 1) != 0) {
            str = systemCondition.package_name;
        }
        if ((i & 2) != 0) {
            num = systemCondition.version_code;
        }
        if ((i & 4) != 0) {
            str2 = systemCondition.build_number;
        }
        if ((i & 8) != 0) {
            str3 = systemCondition.channel_id;
        }
        if ((i & 16) != 0) {
            str4 = systemCondition.platform_brand;
        }
        if ((i & 32) != 0) {
            str5 = systemCondition.platform_os_version;
        }
        if ((i & 64) != 0) {
            num2 = systemCondition.platform_android_version;
        }
        if ((i & 128) != 0) {
            str6 = systemCondition.model;
        }
        if ((i & 256) != 0) {
            str7 = systemCondition.region_code;
        }
        if ((i & 512) != 0) {
            num3 = systemCondition.adg_model;
        }
        if ((i & 1024) != 0) {
            num4 = systemCondition.preview;
        }
        if ((i & 2048) != 0) {
            byteString = systemCondition.unknownFields();
            Intrinsics.checkExpressionValueIsNotNull(byteString, "this.unknownFields()");
        }
        Integer num5 = num4;
        ByteString byteString2 = byteString;
        String str8 = str7;
        Integer num6 = num3;
        Integer num7 = num2;
        String str9 = str6;
        String str10 = str4;
        String str11 = str5;
        return systemCondition.copy(str, num, str2, str3, str10, str11, num7, str9, str8, num6, num5, byteString2);
    }

    @NotNull
    public final SystemCondition copy(@Nullable String package_name, @Nullable Integer version_code, @Nullable String build_number, @Nullable String channel_id, @Nullable String platform_brand, @Nullable String platform_os_version, @Nullable Integer platform_android_version, @Nullable String model, @Nullable String region_code, @Nullable Integer adg_model, @Nullable Integer preview, @NotNull ByteString unknownFields) {
        Intrinsics.checkParameterIsNotNull(unknownFields, "unknownFields");
        return new SystemCondition(package_name, version_code, build_number, channel_id, platform_brand, platform_os_version, platform_android_version, model, region_code, adg_model, preview, unknownFields);
    }

    public boolean equals(@Nullable Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof SystemCondition)) {
            return false;
        }
        SystemCondition systemCondition = (SystemCondition) other;
        return Intrinsics.areEqual(unknownFields(), systemCondition.unknownFields()) && Intrinsics.areEqual(this.package_name, systemCondition.package_name) && Intrinsics.areEqual(this.version_code, systemCondition.version_code) && Intrinsics.areEqual(this.build_number, systemCondition.build_number) && Intrinsics.areEqual(this.channel_id, systemCondition.channel_id) && Intrinsics.areEqual(this.platform_brand, systemCondition.platform_brand) && Intrinsics.areEqual(this.platform_os_version, systemCondition.platform_os_version) && Intrinsics.areEqual(this.platform_android_version, systemCondition.platform_android_version) && Intrinsics.areEqual(this.model, systemCondition.model) && Intrinsics.areEqual(this.region_code, systemCondition.region_code) && Intrinsics.areEqual(this.adg_model, systemCondition.adg_model) && Intrinsics.areEqual(this.preview, systemCondition.preview);
    }

    @Nullable
    public final Integer getAdg_model() {
        return this.adg_model;
    }

    @Nullable
    public final String getBuild_number() {
        return this.build_number;
    }

    @Nullable
    public final String getChannel_id() {
        return this.channel_id;
    }

    @Nullable
    public final String getModel() {
        return this.model;
    }

    @Nullable
    public final String getPackage_name() {
        return this.package_name;
    }

    @Nullable
    public final Integer getPlatform_android_version() {
        return this.platform_android_version;
    }

    @Nullable
    public final String getPlatform_brand() {
        return this.platform_brand;
    }

    @Nullable
    public final String getPlatform_os_version() {
        return this.platform_os_version;
    }

    @Nullable
    public final Integer getPreview() {
        return this.preview;
    }

    @Nullable
    public final String getRegion_code() {
        return this.region_code;
    }

    @Nullable
    public final Integer getVersion_code() {
        return this.version_code;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i != 0) {
            return i;
        }
        String str = this.package_name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 37;
        Integer num = this.version_code;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 37;
        String str2 = this.build_number;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 37;
        String str3 = this.channel_id;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 37;
        String str4 = this.platform_brand;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 37;
        String str5 = this.platform_os_version;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 37;
        Integer num2 = this.platform_android_version;
        int iHashCode7 = (iHashCode6 + (num2 != null ? num2.hashCode() : 0)) * 37;
        String str6 = this.model;
        int iHashCode8 = (iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 37;
        String str7 = this.region_code;
        int iHashCode9 = (iHashCode8 + (str7 != null ? str7.hashCode() : 0)) * 37;
        Integer num3 = this.adg_model;
        int iHashCode10 = (iHashCode9 + (num3 != null ? num3.hashCode() : 0)) * 37;
        Integer num4 = this.preview;
        int iHashCode11 = iHashCode10 + (num4 != null ? num4.hashCode() : 0);
        this.hashCode = iHashCode11;
        return iHashCode11;
    }

    @Override // com.heytap.nearx.protobuff.wire.Message
    public /* bridge */ /* synthetic */ Message.a newBuilder() {
        return (Message.a) m4848newBuilder();
    }

    @Override // com.heytap.nearx.protobuff.wire.Message
    @NotNull
    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.package_name != null) {
            arrayList.add("package_name=" + this.package_name);
        }
        if (this.version_code != null) {
            arrayList.add("version_code=" + this.version_code);
        }
        if (this.build_number != null) {
            arrayList.add("build_number=" + this.build_number);
        }
        if (this.channel_id != null) {
            arrayList.add("channel_id=" + this.channel_id);
        }
        if (this.platform_brand != null) {
            arrayList.add("platform_brand=" + this.platform_brand);
        }
        if (this.platform_os_version != null) {
            arrayList.add("platform_os_version=" + this.platform_os_version);
        }
        if (this.platform_android_version != null) {
            arrayList.add("platform_android_version=" + this.platform_android_version);
        }
        if (this.model != null) {
            arrayList.add("model=" + this.model);
        }
        if (this.region_code != null) {
            arrayList.add("region_code=" + this.region_code);
        }
        if (this.adg_model != null) {
            arrayList.add("adg_model=" + this.adg_model);
        }
        if (this.preview != null) {
            arrayList.add("preview=" + this.preview);
        }
        return CollectionsKt.joinToString$default(arrayList, Consistents.SPLIT_DOS, "SystemCondition{", "}", 0, null, null, 56, null);
    }

    public /* synthetic */ SystemCondition(String str, Integer num, String str2, String str3, String str4, String str5, Integer num2, String str6, String str7, Integer num3, Integer num4, ByteString byteString, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : num2, (i & 128) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? null : num3, (i & 1024) != 0 ? null : num4, (i & 2048) != 0 ? ByteString.EMPTY : byteString);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Shouldn't be used in Kotlin")
    @NotNull
    /* renamed from: newBuilder, reason: collision with other method in class */
    public /* synthetic */ Void m4848newBuilder() {
        throw new AssertionError();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SystemCondition(@Nullable String str, @Nullable Integer num, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable Integer num2, @Nullable String str6, @Nullable String str7, @Nullable Integer num3, @Nullable Integer num4, @NotNull ByteString unknownFields) {
        super(ADAPTER, unknownFields);
        Intrinsics.checkParameterIsNotNull(unknownFields, "unknownFields");
        this.package_name = str;
        this.version_code = num;
        this.build_number = str2;
        this.channel_id = str3;
        this.platform_brand = str4;
        this.platform_os_version = str5;
        this.platform_android_version = num2;
        this.model = str6;
        this.region_code = str7;
        this.adg_model = num3;
        this.preview = num4;
    }
}
