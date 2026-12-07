package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.EntityUpsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.google.android.libraries.wear.companion.setup.watchsetupstatus.WatchSetupStatus;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes3.dex */
public final class zzhsj implements zzhrv {
    private final RoomDatabase zza;
    private final EntityInsertAdapter zzb = new zzhrw(this);
    private final EntityDeleteOrUpdateAdapter zzc = new zzhrx(this);
    private final EntityDeleteOrUpdateAdapter zzd = new zzhry(this);
    private final EntityUpsertAdapter zze = new EntityUpsertAdapter(new zzhrz(this), new zzhsa(this));

    public zzhsj(@NonNull RoomDatabase roomDatabase) {
        this.zza = roomDatabase;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final zzakd zzp(@NonNull String str) {
        switch (str) {
            case "STATE_UNKNOWN":
                return zzakd.STATE_UNKNOWN;
            case "READY":
                return zzakd.READY;
            case "COMPLETE_PENDING":
                return zzakd.COMPLETE_PENDING;
            case "COMPLETE":
                return zzakd.COMPLETE;
            case "UPDATING":
                return zzakd.UPDATING;
            case "OOBE_DONE":
                return zzakd.OOBE_DONE;
            case "STATUS_READY_RESUMABLE_OOBE":
                return zzakd.STATUS_READY_RESUMABLE_OOBE;
            case "STATUS_START_RESUMABLE_OOBE":
                return zzakd.STATUS_START_RESUMABLE_OOBE;
            case "STATUS_CRITICAL_PHASE_COMPLETE":
                return zzakd.STATUS_CRITICAL_PHASE_COMPLETE;
            case "STATUS_EXITING_TO_WATCHFACE":
                return zzakd.STATUS_EXITING_TO_WATCHFACE;
            case "STATUS_WATCH_FAILURE":
                return zzakd.STATUS_WATCH_FAILURE;
            case "STATUS_PHONE_FAILURE":
                return zzakd.STATUS_PHONE_FAILURE;
            default:
                throw new IllegalArgumentException("Can't convert value to enum, unknown value: ".concat(str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final WatchSetupStatus zzq(@NonNull String str) {
        char c;
        int iHashCode = str.hashCode();
        if (iHashCode != -1179202463) {
            if (iHashCode != -476794961) {
                c = (iHashCode == 108966002 && str.equals("FINISHED")) ? (char) 1 : (char) 65535;
            } else if (str.equals("ABORTED")) {
                c = 2;
            }
        } else if (str.equals("STARTED")) {
            c = 0;
        }
        if (c == 0) {
            return WatchSetupStatus.STARTED;
        }
        if (c == 1) {
            return WatchSetupStatus.FINISHED;
        }
        if (c == 2) {
            return WatchSetupStatus.ABORTED;
        }
        throw new IllegalArgumentException("Can't convert value to enum, unknown value: ".concat(str));
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhrv
    public final Object zza(final zzhrt zzhrtVar, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhsd
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return this.zza.zzj(zzhrtVar, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhrv
    public final Object zzb(final zzhrs zzhrsVar, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhsi
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return this.zza.zzh(zzhrsVar, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhrv
    public final Object zzc(final zzhrr zzhrrVar, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhsc
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return this.zza.zzi(zzhrrVar, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhrv
    public final Object zzd(final String str, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, true, false, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhse
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return this.zza.zzk(str, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhrv
    public final Flow zze(final String str) {
        Function1 function1 = new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhsf
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return this.zza.zzl(str, (SQLiteConnection) obj);
            }
        };
        return FlowUtil.createFlow(this.zza, false, new String[]{"watch_setup_status"}, function1);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhrv
    public final Flow zzf(final String str) {
        Function1 function1 = new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhsg
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return this.zza.zzm(str, (SQLiteConnection) obj);
            }
        };
        return FlowUtil.createFlow(this.zza, false, new String[]{"watch_setup_status"}, function1);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzhrv
    public final Object zzg(final List list, Continuation continuation) {
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM watch_setup_status where address NOT IN (");
        StringUtil.appendPlaceholders(sb, list.size());
        sb.append(")");
        final String string = sb.toString();
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzhsh
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
                SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare(string);
                try {
                    Iterator it = list.iterator();
                    int i = 1;
                    while (it.hasNext()) {
                        sQLiteStatementPrepare.mo4747bindText(i, (String) it.next());
                        i++;
                    }
                    sQLiteStatementPrepare.step();
                    Integer numValueOf = Integer.valueOf(SQLiteConnectionUtil.getTotalChangedRows(sQLiteConnection));
                    sQLiteStatementPrepare.close();
                    return numValueOf;
                } catch (Throwable th) {
                    sQLiteStatementPrepare.close();
                    throw th;
                }
            }
        }, continuation);
    }

    public final /* synthetic */ Integer zzh(zzhrs zzhrsVar, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.zzc.handle(sQLiteConnection, zzhrsVar));
    }

    public final /* synthetic */ Integer zzi(zzhrr zzhrrVar, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.zzd.handle(sQLiteConnection, zzhrrVar));
    }

    public final /* synthetic */ Unit zzj(zzhrt zzhrtVar, SQLiteConnection sQLiteConnection) throws Exception {
        this.zze.upsert(sQLiteConnection, (SQLiteConnection) zzhrtVar);
        return Unit.INSTANCE;
    }

    public final /* synthetic */ WatchSetupStatus zzk(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT setup_status FROM watch_setup_status where address==?");
        try {
            sQLiteStatementPrepare.mo4747bindText(1, str);
            WatchSetupStatus watchSetupStatusZzq = null;
            if (sQLiteStatementPrepare.step() && !sQLiteStatementPrepare.isNull(0)) {
                watchSetupStatusZzq = zzq(sQLiteStatementPrepare.getText(0));
            }
            return watchSetupStatusZzq;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ WatchSetupStatus zzl(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT setup_status FROM watch_setup_status where address==?");
        try {
            sQLiteStatementPrepare.mo4747bindText(1, str);
            WatchSetupStatus watchSetupStatusZzq = null;
            if (sQLiteStatementPrepare.step() && !sQLiteStatementPrepare.isNull(0)) {
                watchSetupStatusZzq = zzq(sQLiteStatementPrepare.getText(0));
            }
            return watchSetupStatusZzq;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ zzhru zzm(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("SELECT * FROM watch_setup_status where address==?");
        try {
            sQLiteStatementPrepare.mo4747bindText(1, str);
            return sQLiteStatementPrepare.step() ? new zzhru(sQLiteStatementPrepare.getText(SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, Node.ADDRESS)), zzq(sQLiteStatementPrepare.getText(SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "setup_status"))), zzp(sQLiteStatementPrepare.getText(SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_sent_status"))), zzp(sQLiteStatementPrepare.getText(SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_received_status")))) : null;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    public final /* synthetic */ String zzn(WatchSetupStatus watchSetupStatus) {
        int i = zzhsb.zza[watchSetupStatus.ordinal()];
        if (i == 1) {
            return "STARTED";
        }
        if (i == 2) {
            return "FINISHED";
        }
        if (i == 3) {
            return "ABORTED";
        }
        throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: ".concat(String.valueOf(watchSetupStatus)));
    }

    public final /* synthetic */ String zzo(zzakd zzakdVar) {
        switch (zzhsb.zzb[zzakdVar.ordinal()]) {
            case 1:
                return "STATE_UNKNOWN";
            case 2:
                return "READY";
            case 3:
                return "COMPLETE_PENDING";
            case 4:
                return "COMPLETE";
            case 5:
                return "UPDATING";
            case 6:
                return "OOBE_DONE";
            case 7:
                return "STATUS_READY_RESUMABLE_OOBE";
            case 8:
                return "STATUS_START_RESUMABLE_OOBE";
            case 9:
                return "STATUS_CRITICAL_PHASE_COMPLETE";
            case 10:
                return "STATUS_EXITING_TO_WATCHFACE";
            case 11:
                return "STATUS_WATCH_FAILURE";
            case 12:
                return "STATUS_PHONE_FAILURE";
            default:
                throw new IllegalArgumentException("Can't convert enum to string, unknown enum value: ".concat(String.valueOf(zzakdVar)));
        }
    }
}
