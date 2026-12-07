package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.device_settings.health.SportHealthSetting;
import com.heytap.health.settings.watch.sporthealthsettings.bean.SettingMergeResult;
import com.oplus.aiunit.vision.iyk;
import com.oplus.wearable.linkservice.sdk.common.MessageEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\bR\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010+\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010/\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010 \u001a\u0004\b-\u0010\"\"\u0004\b.\u0010$R\"\u00103\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010&\u001a\u0004\b1\u0010(\"\u0004\b2\u0010*R\"\u00107\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010&\u001a\u0004\b5\u0010(\"\u0004\b6\u0010*R\"\u0010;\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010 \u001a\u0004\b9\u0010\"\"\u0004\b:\u0010$R\"\u0010>\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010&\u001a\u0004\b<\u0010(\"\u0004\b=\u0010*R\"\u0010A\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010&\u001a\u0004\b?\u0010(\"\u0004\b@\u0010*R\"\u0010E\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010 \u001a\u0004\bC\u0010\"\"\u0004\bD\u0010$R\"\u0010H\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010&\u001a\u0004\bF\u0010(\"\u0004\bG\u0010*R\"\u0010K\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010&\u001a\u0004\bI\u0010(\"\u0004\bJ\u0010*R\"\u0010O\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010 \u001a\u0004\bM\u0010\"\"\u0004\bN\u0010$R\"\u0010S\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010&\u001a\u0004\bQ\u0010(\"\u0004\bR\u0010*R\"\u0010V\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010&\u001a\u0004\bT\u0010(\"\u0004\bU\u0010*R\"\u0010Y\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010 \u001a\u0004\bW\u0010\"\"\u0004\bX\u0010$R\"\u0010\\\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010&\u001a\u0004\bZ\u0010(\"\u0004\b[\u0010*R\"\u0010_\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010&\u001a\u0004\b]\u0010(\"\u0004\b^\u0010*R\"\u0010b\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010 \u001a\u0004\b`\u0010\"\"\u0004\ba\u0010$R\"\u0010e\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010&\u001a\u0004\bc\u0010(\"\u0004\bd\u0010*R\"\u0010h\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010&\u001a\u0004\bf\u0010(\"\u0004\bg\u0010*R\"\u0010j\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010 \u001a\u0004\bL\u0010\"\"\u0004\bi\u0010$R\"\u0010l\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010&\u001a\u0004\bP\u0010(\"\u0004\bk\u0010*R\"\u0010o\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010&\u001a\u0004\bm\u0010(\"\u0004\bn\u0010*¨\u0006p"}, d2 = {"Lcom/oplus/aiunit/vision/jyk;", "Lcom/oplus/aiunit/vision/y5;", "<init>", "()V", "", "Lcom/heytap/health/device_settings/health/SportHealthSetting;", "d", "()Ljava/util/List;", "item", "", "deviceModel", "Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "b", "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;)Lcom/oplus/wearable/linkservice/sdk/common/MessageEvent;", "Lcom/oplus/aiunit/vision/c36;", "deviceSettings", "Lcom/oplus/aiunit/vision/jhh;", "dbRepository", "Lcom/heytap/health/settings/watch/sporthealthsettings/bean/SettingMergeResult;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/c36;Lcom/oplus/aiunit/vision/jhh;)Lcom/heytap/health/settings/watch/sporthealthsettings/bean/SettingMergeResult;", "settings", "value", "", "modifyTime", "", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/health/device_settings/health/SportHealthSetting;Ljava/lang/String;I)V", "j", "()Lcom/oplus/aiunit/vision/y5;", "", "c", "Z", CmcdData.OBJECT_TYPE_MANIFEST, "()Z", "setAutoRecognizeSportEnable", "(Z)V", "autoRecognizeSportEnable", "I", "getAutoRecognizeModifyTime", "()I", "setAutoRecognizeModifyTime", "(I)V", "autoRecognizeModifyTime", "e", "v", "setSportRunEnable", "sportRunEnable", "f", "w", "setSportRunRecordType", "sportRunRecordType", "g", "getSportRunModifyTime", "setSportRunModifyTime", "sportRunModifyTime", CmcdData.STREAMING_FORMAT_HLS, "z", "setSportWalkEnable", "sportWalkEnable", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "setSportWalkRecordType", "sportWalkRecordType", "getSportWalkModifyTime", "setSportWalkModifyTime", "sportWalkModifyTime", "k", "t", "setSportRowingEnable", "sportRowingEnable", "u", "setSportRowingRecordType", "sportRowingRecordType", "getSportRowingModifyTime", "setSportRowingModifyTime", "sportRowingModifyTime", "n", TtmlNode.TAG_P, "setSportEllipticalEnable", "sportEllipticalEnable", "o", "q", "setSportEllipticalRecordType", "sportEllipticalRecordType", "getSportEllipticalModifyTime", "setSportEllipticalModifyTime", "sportEllipticalModifyTime", "r", "setSportRideEnable", "sportRideEnable", CmcdData.STREAMING_FORMAT_SS, "setSportRideRecordType", "sportRideRecordType", "getSportRideModifyTime", "setSportRideModifyTime", "sportRideModifyTime", "x", "setSportSwimEnable", "sportSwimEnable", "y", "setSportSwimRecordType", "sportSwimRecordType", "getSportSwimModifyTime", "setSportSwimModifyTime", "sportSwimModifyTime", "setSportClimbeEnable", "sportClimbeEnable", "setSportClimbeRecordType", "sportClimbeRecordType", "getSportClimbeModifyTime", "setSportClimbeModifyTime", "sportClimbeModifyTime", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class jyk extends y5 {

    /* renamed from: d, reason: from kotlin metadata */
    public int autoRecognizeModifyTime;

    /* renamed from: g, reason: from kotlin metadata */
    public int sportRunModifyTime;

    /* renamed from: j, reason: from kotlin metadata */
    public int sportWalkModifyTime;

    /* renamed from: m, reason: from kotlin metadata */
    public int sportRowingModifyTime;

    /* renamed from: p, reason: from kotlin metadata */
    public int sportEllipticalModifyTime;

    /* renamed from: s, reason: from kotlin metadata */
    public int sportRideModifyTime;

    /* renamed from: v, reason: from kotlin metadata */
    public int sportSwimModifyTime;

    /* renamed from: y, reason: from kotlin metadata */
    public int sportClimbeModifyTime;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean autoRecognizeSportEnable = true;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean sportRunEnable = true;

    /* renamed from: f, reason: from kotlin metadata */
    public int sportRunRecordType = 1;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean sportWalkEnable = true;

    /* renamed from: i, reason: from kotlin metadata */
    public int sportWalkRecordType = 1;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean sportRowingEnable = true;

    /* renamed from: l, reason: from kotlin metadata */
    public int sportRowingRecordType = 1;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean sportEllipticalEnable = true;

    /* renamed from: o, reason: from kotlin metadata */
    public int sportEllipticalRecordType = 1;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean sportRideEnable = true;

    /* renamed from: r, reason: from kotlin metadata */
    public int sportRideRecordType = 1;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean sportSwimEnable = true;

    /* renamed from: u, reason: from kotlin metadata */
    public int sportSwimRecordType = 1;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean sportClimbeEnable = true;

    /* renamed from: x, reason: from kotlin metadata */
    public int sportClimbeRecordType = 1;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SportHealthSetting.values().length];
            try {
                iArr[SportHealthSetting.AUTO_RECOGNIZE_SPORT_ENABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SportHealthSetting.AUTO_RECOGNIZE_SPORT_RUN_ENABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SportHealthSetting.AUTO_RECOGNIZE_SPORT_WALK_ENABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SportHealthSetting.AUTO_RECOGNIZE_SPORT_ROWING_ENABLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SportHealthSetting.AUTO_RECOGNIZE_SPORT_ELLIPTICAL_ENABLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[SportHealthSetting.AUTO_RECOGNIZE_SPORT_RIDE_ENABLE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[SportHealthSetting.AUTO_RECOGNIZE_SPORT_SWIM_ENABLE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[SportHealthSetting.AUTO_RECOGNIZE_SPORT_CLIMBE_ENABLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[SportHealthSetting.AUTO_RECOGNIZE_SPORT_RUN_RECORDTYPE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[SportHealthSetting.AUTO_RECOGNIZE_SPORT_WALK_RECORDTYPE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[SportHealthSetting.AUTO_RECOGNIZE_SPORT_ROWING_RECORDTYPE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[SportHealthSetting.AUTO_RECOGNIZE_SPORT_ELLIPTICAL_RECORDTYPE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[SportHealthSetting.AUTO_RECOGNIZE_SPORT_RIDE_RECORDTYPE.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[SportHealthSetting.AUTO_RECOGNIZE_SPORT_SWIM_RECORDTYPE.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* renamed from: A, reason: from getter */
    public final int getSportWalkRecordType() {
        return this.sportWalkRecordType;
    }

    @Override // com.oplus.aiunit.vision.y5
    @Nullable
    public MessageEvent b(@NotNull SportHealthSetting item, @NotNull String deviceModel) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        boolean zH = h(deviceModel);
        switch (a.$EnumSwitchMapping$0[item.ordinal()]) {
            case 1:
                f2b.o(getTAG(), "build settings pb msg, setting name=AUTO_RECOGNIZE_SPORT_ENABLE value=" + bbo.h(this.autoRecognizeSportEnable));
                return d5c.i(this.autoRecognizeSportEnable, zH);
            case 2:
                f2b.o(getTAG(), "build settings pb msg, setting name=AUTO_RECOGNIZE_SPORT_RUN_ENABLE value=" + bbo.h(this.sportRunEnable) + " type=" + this.sportRunRecordType);
                return d5c.j(this.sportRunEnable, 1, this.sportRunRecordType, zH);
            case 3:
                f2b.o(getTAG(), "build settings pb msg, setting name=ITEM_TYPE_SPORT_WALK value=" + bbo.h(this.sportWalkEnable) + " type=" + this.sportWalkRecordType);
                return d5c.j(this.sportWalkEnable, 2, this.sportWalkRecordType, zH);
            case 4:
                f2b.o(getTAG(), "build settings pb msg, setting name=AUTO_RECOGNIZE_SPORT_ROWING_ENABLE value=" + bbo.h(this.sportRowingEnable) + " type=" + this.sportRowingRecordType);
                return d5c.j(this.sportRowingEnable, 3, this.sportRowingRecordType, zH);
            case 5:
                f2b.o(getTAG(), "build settings pb msg, setting name=AUTO_RECOGNIZE_SPORT_ELLIPTICAL_ENABLE value=" + bbo.h(this.sportEllipticalEnable) + " type=" + this.sportEllipticalRecordType);
                return d5c.j(this.sportEllipticalEnable, 4, this.sportEllipticalRecordType, zH);
            case 6:
                f2b.o(getTAG(), "build settings pb msg, setting name=AUTO_RECOGNIZE_SPORT_RIDE_ENABLE value=" + bbo.h(this.sportRideEnable) + " type=" + this.sportRideRecordType);
                return d5c.j(this.sportRideEnable, 5, this.sportRideRecordType, zH);
            case 7:
                f2b.o(getTAG(), "build settings pb msg, setting name=AUTO_RECOGNIZE_SPORT_SWIM_ENABLE value=" + bbo.h(this.sportSwimEnable) + " type=" + this.sportSwimRecordType);
                return d5c.j(this.sportSwimEnable, 6, this.sportSwimRecordType, zH);
            case 8:
                f2b.o(getTAG(), "build settings pb msg, setting name=AUTO_RECOGNIZE_SPORT_CLIMBE_ENABLE value=" + bbo.h(this.sportClimbeEnable) + " type=" + this.sportClimbeRecordType);
                return d5c.j(this.sportClimbeEnable, 7, this.sportClimbeRecordType, zH);
            default:
                return null;
        }
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public List<SportHealthSetting> d() {
        return CollectionsKt.listOf((Object[]) new SportHealthSetting[]{SportHealthSetting.AUTO_RECOGNIZE_SPORT_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_RUN_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_RUN_RECORDTYPE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_WALK_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_WALK_RECORDTYPE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_ROWING_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_ROWING_RECORDTYPE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_ELLIPTICAL_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_ELLIPTICAL_RECORDTYPE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_RIDE_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_RIDE_RECORDTYPE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_SWIM_ENABLE, SportHealthSetting.AUTO_RECOGNIZE_SPORT_SWIM_RECORDTYPE});
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public SettingMergeResult i(@NotNull c36 deviceSettings, @NotNull jhh dbRepository) {
        Intrinsics.checkNotNullParameter(deviceSettings, "deviceSettings");
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        iyk iykVarW = deviceSettings.w();
        if (iykVarW != null) {
            iyk.f fVarF = iykVarW.f();
            if (fVarF != null) {
                int iA = fVarF.a();
                boolean z = fVarF.c() != this.autoRecognizeSportEnable;
                if (iA != 0 && iA >= this.autoRecognizeModifyTime) {
                    f2b.o(getTAG(), "Device SportsAutoRecognize setting modify time is large than local");
                    if (z) {
                        this.autoRecognizeSportEnable = fVarF.c();
                        SportHealthSetting sportHealthSetting = SportHealthSetting.AUTO_RECOGNIZE_SPORT_ENABLE;
                        arrayList2.add(sportHealthSetting);
                        dbRepository.c0(sportHealthSetting, bbo.s(fVarF.b()), iA * 1000, khh.INSTANCE.b(sportHealthSetting));
                    }
                } else if (z) {
                    arrayList.add(SportHealthSetting.AUTO_RECOGNIZE_SPORT_ENABLE);
                }
            }
            iyk.e eVarE = iykVarW.e();
            if (eVarE != null) {
                int iA2 = eVarE.a();
                boolean z2 = eVarE.c() != this.sportRunEnable;
                boolean z3 = eVarE.d() != this.sportRunRecordType;
                if (iA2 != 0 && iA2 >= this.sportRunModifyTime) {
                    f2b.o(getTAG(), "Device SportsAutoRecognize run setting modify time is large than local");
                    if (z2) {
                        this.sportRunEnable = eVarE.c();
                        SportHealthSetting sportHealthSetting2 = SportHealthSetting.AUTO_RECOGNIZE_SPORT_RUN_ENABLE;
                        arrayList2.add(sportHealthSetting2);
                        dbRepository.c0(sportHealthSetting2, bbo.s(eVarE.b()), iA2 * 1000, khh.INSTANCE.b(sportHealthSetting2));
                    }
                    if (z3) {
                        this.sportRunRecordType = eVarE.d();
                        SportHealthSetting sportHealthSetting3 = SportHealthSetting.AUTO_RECOGNIZE_SPORT_RUN_RECORDTYPE;
                        arrayList2.add(sportHealthSetting3);
                        dbRepository.c0(sportHealthSetting3, bbo.s(eVarE.d()), iA2 * 1000, khh.INSTANCE.b(sportHealthSetting3));
                    }
                } else if (z2 || z3) {
                    arrayList.add(SportHealthSetting.AUTO_RECOGNIZE_SPORT_RUN_ENABLE);
                }
            }
            iyk.h hVarH = iykVarW.h();
            if (hVarH != null) {
                int iA3 = hVarH.a();
                boolean z4 = hVarH.c() != this.sportWalkEnable;
                boolean z5 = hVarH.d() != this.sportWalkRecordType;
                if (iA3 != 0 && iA3 >= this.sportWalkModifyTime) {
                    f2b.o(getTAG(), "Device SportsAutoRecognize walk setting modify time is large than local");
                    if (z4) {
                        this.sportWalkEnable = hVarH.c();
                        SportHealthSetting sportHealthSetting4 = SportHealthSetting.AUTO_RECOGNIZE_SPORT_WALK_ENABLE;
                        arrayList2.add(sportHealthSetting4);
                        dbRepository.c0(sportHealthSetting4, bbo.s(hVarH.b()), iA3 * 1000, khh.INSTANCE.b(sportHealthSetting4));
                    }
                    if (z5) {
                        this.sportWalkRecordType = hVarH.d();
                        SportHealthSetting sportHealthSetting5 = SportHealthSetting.AUTO_RECOGNIZE_SPORT_WALK_RECORDTYPE;
                        arrayList2.add(sportHealthSetting5);
                        dbRepository.c0(sportHealthSetting5, bbo.s(hVarH.d()), iA3 * 1000, khh.INSTANCE.b(sportHealthSetting5));
                    }
                } else if (z4 || z5) {
                    arrayList.add(SportHealthSetting.AUTO_RECOGNIZE_SPORT_WALK_ENABLE);
                }
            }
            iyk.d dVarD = iykVarW.d();
            if (dVarD != null) {
                int iA4 = dVarD.a();
                boolean z6 = dVarD.c() != this.sportRowingEnable;
                boolean z7 = dVarD.d() != this.sportRowingRecordType;
                if (iA4 == 0 || iA4 < this.sportRowingModifyTime) {
                    boolean z8 = dVarD.c() != this.sportRowingEnable;
                    boolean z9 = dVarD.d() != this.sportRowingRecordType;
                    if (z8 || z9) {
                        arrayList.add(SportHealthSetting.AUTO_RECOGNIZE_SPORT_ROWING_ENABLE);
                    }
                } else {
                    f2b.o(getTAG(), "Device SportsAutoRecognize rowing setting modify time is large than local");
                    if (z6) {
                        this.sportRowingEnable = dVarD.c();
                        SportHealthSetting sportHealthSetting6 = SportHealthSetting.AUTO_RECOGNIZE_SPORT_ROWING_ENABLE;
                        arrayList2.add(sportHealthSetting6);
                        dbRepository.c0(sportHealthSetting6, bbo.s(dVarD.b()), iA4 * 1000, khh.INSTANCE.b(sportHealthSetting6));
                    }
                    if (z7) {
                        this.sportRowingRecordType = dVarD.d();
                        SportHealthSetting sportHealthSetting7 = SportHealthSetting.AUTO_RECOGNIZE_SPORT_ROWING_RECORDTYPE;
                        arrayList2.add(sportHealthSetting7);
                        dbRepository.c0(sportHealthSetting7, bbo.s(dVarD.d()), iA4 * 1000, khh.INSTANCE.b(sportHealthSetting7));
                    }
                }
            }
            iyk.b bVarB = iykVarW.b();
            if (bVarB != null) {
                int iA5 = bVarB.a();
                boolean z10 = bVarB.c() != this.sportEllipticalEnable;
                boolean z11 = bVarB.d() != this.sportEllipticalRecordType;
                if (iA5 != 0 && iA5 >= this.sportEllipticalModifyTime) {
                    f2b.o(getTAG(), "Device SportsAutoRecognize elliptical setting modify time is large than local");
                    if (z10) {
                        this.sportEllipticalEnable = bVarB.c();
                        SportHealthSetting sportHealthSetting8 = SportHealthSetting.AUTO_RECOGNIZE_SPORT_ELLIPTICAL_ENABLE;
                        arrayList2.add(sportHealthSetting8);
                        dbRepository.c0(sportHealthSetting8, bbo.s(bVarB.b()), iA5 * 1000, khh.INSTANCE.b(sportHealthSetting8));
                    }
                    if (z11) {
                        this.sportEllipticalRecordType = bVarB.d();
                        SportHealthSetting sportHealthSetting9 = SportHealthSetting.AUTO_RECOGNIZE_SPORT_ELLIPTICAL_RECORDTYPE;
                        arrayList2.add(sportHealthSetting9);
                        dbRepository.c0(sportHealthSetting9, bbo.s(bVarB.d()), iA5 * 1000, khh.INSTANCE.b(sportHealthSetting9));
                    }
                } else if (z10 || z11) {
                    arrayList.add(SportHealthSetting.AUTO_RECOGNIZE_SPORT_ELLIPTICAL_ENABLE);
                }
            }
            iyk.c cVarC = iykVarW.c();
            if (cVarC != null) {
                int iA6 = cVarC.a();
                boolean z12 = cVarC.c() != this.sportRideEnable;
                boolean z13 = cVarC.d() != this.sportRideRecordType;
                if (iA6 != 0 && iA6 >= this.sportRideModifyTime) {
                    f2b.o(getTAG(), "Device SportsAutoRecognize ride setting modify time is large than local");
                    if (z12) {
                        this.sportRideEnable = cVarC.c();
                        SportHealthSetting sportHealthSetting10 = SportHealthSetting.AUTO_RECOGNIZE_SPORT_RIDE_ENABLE;
                        arrayList2.add(sportHealthSetting10);
                        dbRepository.c0(sportHealthSetting10, bbo.s(cVarC.b()), iA6 * 1000, khh.INSTANCE.b(sportHealthSetting10));
                    }
                    if (z13) {
                        this.sportRideRecordType = cVarC.d();
                        SportHealthSetting sportHealthSetting11 = SportHealthSetting.AUTO_RECOGNIZE_SPORT_RIDE_RECORDTYPE;
                        arrayList2.add(sportHealthSetting11);
                        dbRepository.c0(sportHealthSetting11, bbo.s(cVarC.d()), iA6 * 1000, khh.INSTANCE.b(sportHealthSetting11));
                    }
                } else if (z12 || z13) {
                    arrayList.add(SportHealthSetting.AUTO_RECOGNIZE_SPORT_RIDE_ENABLE);
                }
            }
            iyk.g gVarG = iykVarW.g();
            if (gVarG != null) {
                int iA7 = gVarG.a();
                boolean z14 = gVarG.c() != this.sportSwimEnable;
                boolean z15 = gVarG.d() != this.sportSwimRecordType;
                if (iA7 != 0 && iA7 >= this.sportSwimModifyTime) {
                    f2b.o(getTAG(), "Device SportsAutoRecognize swim setting modify time is large than local");
                    if (z14) {
                        this.sportSwimEnable = gVarG.c();
                        SportHealthSetting sportHealthSetting12 = SportHealthSetting.AUTO_RECOGNIZE_SPORT_SWIM_ENABLE;
                        arrayList2.add(sportHealthSetting12);
                        dbRepository.c0(sportHealthSetting12, bbo.s(gVarG.b()), iA7 * 1000, khh.INSTANCE.b(sportHealthSetting12));
                    }
                    if (z15) {
                        this.sportSwimRecordType = gVarG.d();
                        SportHealthSetting sportHealthSetting13 = SportHealthSetting.AUTO_RECOGNIZE_SPORT_SWIM_RECORDTYPE;
                        arrayList2.add(sportHealthSetting13);
                        dbRepository.c0(sportHealthSetting13, bbo.s(gVarG.d()), iA7 * 1000, khh.INSTANCE.b(sportHealthSetting13));
                    }
                } else if (z14 || z15) {
                    arrayList.add(SportHealthSetting.AUTO_RECOGNIZE_SPORT_SWIM_ENABLE);
                }
            }
            iyk.a aVarA = iykVarW.a();
            if (aVarA != null) {
                int iA8 = aVarA.a();
                boolean z16 = aVarA.c() != this.sportClimbeEnable;
                boolean z17 = aVarA.d() != this.sportClimbeRecordType;
                if (iA8 != 0 && iA8 >= this.sportClimbeModifyTime) {
                    if (z16) {
                        this.sportClimbeEnable = aVarA.c();
                        SportHealthSetting sportHealthSetting14 = SportHealthSetting.AUTO_RECOGNIZE_SPORT_CLIMBE_ENABLE;
                        arrayList2.add(sportHealthSetting14);
                        dbRepository.c0(sportHealthSetting14, bbo.s(aVarA.b()), iA8 * 1000, khh.INSTANCE.b(sportHealthSetting14));
                    }
                    if (z17) {
                        this.sportClimbeRecordType = aVarA.d();
                        SportHealthSetting sportHealthSetting15 = SportHealthSetting.AUTO_RECOGNIZE_SPORT_CLIMB_RECORDTYPE;
                        arrayList2.add(sportHealthSetting15);
                        dbRepository.c0(sportHealthSetting15, bbo.s(aVarA.d()), iA8 * 1000, khh.INSTANCE.b(sportHealthSetting15));
                    }
                }
            }
        }
        return new SettingMergeResult(arrayList, arrayList2);
    }

    @Override // com.oplus.aiunit.vision.y5
    @NotNull
    public y5 j() {
        return new jyk();
    }

    @Override // com.oplus.aiunit.vision.y5
    public void l(@NotNull SportHealthSetting settings, @NotNull String value, int modifyTime) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(value, "value");
        switch (a.$EnumSwitchMapping$0[settings.ordinal()]) {
            case 1:
                this.autoRecognizeSportEnable = bbo.w(value);
                this.autoRecognizeModifyTime = modifyTime;
                break;
            case 2:
                this.sportRunEnable = bbo.w(value);
                this.sportRunModifyTime = modifyTime;
                break;
            case 3:
                this.sportWalkEnable = bbo.w(value);
                this.sportWalkModifyTime = modifyTime;
                break;
            case 4:
                this.sportRowingEnable = bbo.w(value);
                this.sportRowingModifyTime = modifyTime;
                break;
            case 5:
                this.sportEllipticalEnable = bbo.w(value);
                this.sportEllipticalModifyTime = modifyTime;
                break;
            case 6:
                this.sportRideEnable = bbo.w(value);
                this.sportRideModifyTime = modifyTime;
                break;
            case 7:
                this.sportSwimEnable = bbo.w(value);
                this.sportSwimModifyTime = modifyTime;
                break;
            case 8:
            default:
                f2b.o(getTAG(), "unknown setting item = " + settings.name());
                break;
            case 9:
                this.sportRunRecordType = bbo.v(value);
                break;
            case 10:
                this.sportWalkRecordType = bbo.v(value);
                break;
            case 11:
                this.sportRowingRecordType = bbo.v(value);
                break;
            case 12:
                this.sportEllipticalRecordType = bbo.v(value);
                break;
            case 13:
                this.sportRideRecordType = bbo.v(value);
                break;
            case 14:
                this.sportSwimRecordType = bbo.v(value);
                break;
        }
    }

    /* renamed from: m, reason: from getter */
    public final boolean getAutoRecognizeSportEnable() {
        return this.autoRecognizeSportEnable;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getSportClimbeEnable() {
        return this.sportClimbeEnable;
    }

    /* renamed from: o, reason: from getter */
    public final int getSportClimbeRecordType() {
        return this.sportClimbeRecordType;
    }

    /* renamed from: p, reason: from getter */
    public final boolean getSportEllipticalEnable() {
        return this.sportEllipticalEnable;
    }

    /* renamed from: q, reason: from getter */
    public final int getSportEllipticalRecordType() {
        return this.sportEllipticalRecordType;
    }

    /* renamed from: r, reason: from getter */
    public final boolean getSportRideEnable() {
        return this.sportRideEnable;
    }

    /* renamed from: s, reason: from getter */
    public final int getSportRideRecordType() {
        return this.sportRideRecordType;
    }

    /* renamed from: t, reason: from getter */
    public final boolean getSportRowingEnable() {
        return this.sportRowingEnable;
    }

    /* renamed from: u, reason: from getter */
    public final int getSportRowingRecordType() {
        return this.sportRowingRecordType;
    }

    /* renamed from: v, reason: from getter */
    public final boolean getSportRunEnable() {
        return this.sportRunEnable;
    }

    /* renamed from: w, reason: from getter */
    public final int getSportRunRecordType() {
        return this.sportRunRecordType;
    }

    /* renamed from: x, reason: from getter */
    public final boolean getSportSwimEnable() {
        return this.sportSwimEnable;
    }

    /* renamed from: y, reason: from getter */
    public final int getSportSwimRecordType() {
        return this.sportSwimRecordType;
    }

    /* renamed from: z, reason: from getter */
    public final boolean getSportWalkEnable() {
        return this.sportWalkEnable;
    }
}
