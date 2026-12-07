package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.android.gms.internal.wear_companion.zzfjm;
import com.heytap.databaseengine.option.DataSyncOption;
import com.heytap.databaseengineservice.sync.syncdata.SyncSleepDayStat;
import com.heytap.databaseengineservice.sync.syncdata.bloodsugar.SyncBloodSugar;
import com.heytap.databaseengineservice.sync.syncdata.bloodsugar.SyncBloodSugarStat;
import com.heytap.databaseengineservice.sync.syncdata.bloodsugar.SyncBloodSugarWarning;
import com.heytap.databaseengineservice.sync.syncdata.wristtemperature.SyncWristTemperature;
import com.heytap.databaseengineservice.sync.syncdata.wristtemperature.SyncWristTemperatureStat;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/oplus/aiunit/vision/r4m;", "", "<init>", "()V", "Lcom/heytap/databaseengine/option/DataSyncOption;", "syncOption", "", "d", "(Lcom/heytap/databaseengine/option/DataSyncOption;)V", "", "", "needSyncList", "c", "(Ljava/util/List;)V", "type", "Lcom/oplus/aiunit/vision/v8;", "b", "(I)Lcom/oplus/aiunit/vision/v8;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/heytap/databaseengine/option/DataSyncOption;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSyncFriendDataUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SyncFriendDataUtil.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncFriendDataUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,107:1\n1869#2,2:108\n*S KotlinDebug\n*F\n+ 1 SyncFriendDataUtil.kt\ncom/heytap/databaseengineservice/sync/syncdata/SyncFriendDataUtil\n*L\n65#1:108,2\n*E\n"})
/* loaded from: classes8.dex */
public final class r4m {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final List<Integer> c = CollectionsKt.mutableListOf(1002, 1001, 1009, 1008, 1019, 1011, 1010, 1018, 1017, 1015, 1014, 1050, 1052, Integer.valueOf(AnalyticsListener.EVENT_VIDEO_CODEC_ERROR), 1049, Integer.valueOf(zzfjm.zzC), 1048, 1063, 1064, 1058, 1059, 1060, 1073, 1074, 1072, 1071);

    /* renamed from: a, reason: from kotlin metadata */
    public DataSyncOption syncOption;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/r4m$a;", "", "<init>", "()V", "", "", "dataTable", "Ljava/util/List;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/List;", "", "TAG", "Ljava/lang/String;", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.oplus.aiunit.vision.r4m$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<Integer> a() {
            return r4m.c;
        }

        public Companion() {
        }
    }

    public final v8 b(int type) {
        DataSyncOption dataSyncOption = null;
        if (type == 1001) {
            DataSyncOption dataSyncOption2 = this.syncOption;
            if (dataSyncOption2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption2;
            }
            return new jfm(dataSyncOption);
        }
        if (type == 1002) {
            DataSyncOption dataSyncOption3 = this.syncOption;
            if (dataSyncOption3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption3;
            }
            return new efm(dataSyncOption);
        }
        if (type == 1014) {
            DataSyncOption dataSyncOption4 = this.syncOption;
            if (dataSyncOption4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption4;
            }
            return new jem(dataSyncOption);
        }
        if (type == 1015) {
            DataSyncOption dataSyncOption5 = this.syncOption;
            if (dataSyncOption5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption5;
            }
            return new oem(dataSyncOption);
        }
        if (type == 1030) {
            DataSyncOption dataSyncOption6 = this.syncOption;
            if (dataSyncOption6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption6;
            }
            return new drd(dataSyncOption);
        }
        if (type == 1046) {
            DataSyncOption dataSyncOption7 = this.syncOption;
            if (dataSyncOption7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption7;
            }
            return new ldm(dataSyncOption);
        }
        if (type == 1052) {
            DataSyncOption dataSyncOption8 = this.syncOption;
            if (dataSyncOption8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption8;
            }
            return new SyncSleepDayStat(dataSyncOption);
        }
        if (type == 1063) {
            DataSyncOption dataSyncOption9 = this.syncOption;
            if (dataSyncOption9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption9;
            }
            return new SyncWristTemperature(dataSyncOption);
        }
        if (type == 1064) {
            DataSyncOption dataSyncOption10 = this.syncOption;
            if (dataSyncOption10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("syncOption");
            } else {
                dataSyncOption = dataSyncOption10;
            }
            return new SyncWristTemperatureStat(dataSyncOption);
        }
        switch (type) {
            case 1008:
                DataSyncOption dataSyncOption11 = this.syncOption;
                if (dataSyncOption11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("syncOption");
                } else {
                    dataSyncOption = dataSyncOption11;
                }
                return new m7m(dataSyncOption);
            case 1009:
                DataSyncOption dataSyncOption12 = this.syncOption;
                if (dataSyncOption12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("syncOption");
                } else {
                    dataSyncOption = dataSyncOption12;
                }
                return new c7m(dataSyncOption);
            case 1010:
                DataSyncOption dataSyncOption13 = this.syncOption;
                if (dataSyncOption13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("syncOption");
                } else {
                    dataSyncOption = dataSyncOption13;
                }
                return new ccm(dataSyncOption);
            case 1011:
                DataSyncOption dataSyncOption14 = this.syncOption;
                if (dataSyncOption14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("syncOption");
                } else {
                    dataSyncOption = dataSyncOption14;
                }
                return new hcm(dataSyncOption);
            default:
                switch (type) {
                    case 1017:
                        DataSyncOption dataSyncOption15 = this.syncOption;
                        if (dataSyncOption15 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("syncOption");
                        } else {
                            dataSyncOption = dataSyncOption15;
                        }
                        return new zfm(dataSyncOption);
                    case 1018:
                        DataSyncOption dataSyncOption16 = this.syncOption;
                        if (dataSyncOption16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("syncOption");
                        } else {
                            dataSyncOption = dataSyncOption16;
                        }
                        return new egm(dataSyncOption);
                    case 1019:
                        DataSyncOption dataSyncOption17 = this.syncOption;
                        if (dataSyncOption17 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("syncOption");
                        } else {
                            dataSyncOption = dataSyncOption17;
                        }
                        return new w7m(dataSyncOption);
                    default:
                        switch (type) {
                            case 1048:
                                DataSyncOption dataSyncOption18 = this.syncOption;
                                if (dataSyncOption18 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("syncOption");
                                } else {
                                    dataSyncOption = dataSyncOption18;
                                }
                                return new j2m(dataSyncOption);
                            case 1049:
                                DataSyncOption dataSyncOption19 = this.syncOption;
                                if (dataSyncOption19 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("syncOption");
                                } else {
                                    dataSyncOption = dataSyncOption19;
                                }
                                return new wcm(dataSyncOption);
                            case 1050:
                                DataSyncOption dataSyncOption20 = this.syncOption;
                                if (dataSyncOption20 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("syncOption");
                                } else {
                                    dataSyncOption = dataSyncOption20;
                                }
                                return new yem(dataSyncOption);
                            default:
                                switch (type) {
                                    case 1058:
                                        DataSyncOption dataSyncOption21 = this.syncOption;
                                        if (dataSyncOption21 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("syncOption");
                                        } else {
                                            dataSyncOption = dataSyncOption21;
                                        }
                                        return new SyncBloodSugar(dataSyncOption);
                                    case 1059:
                                        DataSyncOption dataSyncOption22 = this.syncOption;
                                        if (dataSyncOption22 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("syncOption");
                                        } else {
                                            dataSyncOption = dataSyncOption22;
                                        }
                                        return new SyncBloodSugarStat(dataSyncOption);
                                    case 1060:
                                        DataSyncOption dataSyncOption23 = this.syncOption;
                                        if (dataSyncOption23 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("syncOption");
                                        } else {
                                            dataSyncOption = dataSyncOption23;
                                        }
                                        return new SyncBloodSugarWarning(dataSyncOption);
                                    default:
                                        switch (type) {
                                            case 1071:
                                                DataSyncOption dataSyncOption24 = this.syncOption;
                                                if (dataSyncOption24 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("syncOption");
                                                } else {
                                                    dataSyncOption = dataSyncOption24;
                                                }
                                                return new mcm(dataSyncOption);
                                            case 1072:
                                                DataSyncOption dataSyncOption25 = this.syncOption;
                                                if (dataSyncOption25 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("syncOption");
                                                } else {
                                                    dataSyncOption = dataSyncOption25;
                                                }
                                                return new sbm(dataSyncOption);
                                            case 1073:
                                                DataSyncOption dataSyncOption26 = this.syncOption;
                                                if (dataSyncOption26 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("syncOption");
                                                } else {
                                                    dataSyncOption = dataSyncOption26;
                                                }
                                                return new bam(dataSyncOption);
                                            case 1074:
                                                DataSyncOption dataSyncOption27 = this.syncOption;
                                                if (dataSyncOption27 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("syncOption");
                                                } else {
                                                    dataSyncOption = dataSyncOption27;
                                                }
                                                return new lam(dataSyncOption);
                                            default:
                                                return null;
                                        }
                                }
                        }
                }
        }
    }

    public final void c(List<Integer> needSyncList) {
        Iterator<T> it = needSyncList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            try {
                v8 v8VarB = b(iIntValue);
                if (v8VarB != null) {
                    v8VarB.b();
                }
            } catch (Exception e) {
                wm4.b("SyncFriendDataUtil", "sync error, data table type:" + iIntValue + ", e:" + e.getMessage());
            }
        }
    }

    public final void d(@NotNull DataSyncOption syncOption) {
        Intrinsics.checkNotNullParameter(syncOption, "syncOption");
        this.syncOption = syncOption;
        c(c);
    }
}
