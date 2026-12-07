package com.google.android.gms.internal.wear_companion;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteConnectionUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.google.android.libraries.wear.companion.setup.model.ConnectionType;
import com.oplus.wearable.linkservice.sdk.Node;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class zzgpe implements zzgoy {
    private final RoomDatabase zza;
    private final EntityInsertAdapter zzb = new zzgoz(this);

    public zzgpe(@NonNull RoomDatabase roomDatabase) {
        this.zza = roomDatabase;
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgoy
    public final Object zza(final zzgpf zzgpfVar, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzgpd
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return this.zza.zzd(zzgpfVar, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgoy
    public final Object zzb(final String str, Continuation continuation) {
        return DBUtil.performSuspending(this.zza, true, false, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzgpb
            /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0060  */
            /* JADX WARN: Removed duplicated region for block: B:32:0x0076 A[Catch: all -> 0x0067, TryCatch #0 {all -> 0x0067, blocks: (B:3:0x000b, B:5:0x0020, B:26:0x0064, B:33:0x0078, B:29:0x0069, B:30:0x0072, B:31:0x0073, B:32:0x0076), top: B:40:0x000b }] */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final /* synthetic */ Object invoke(Object obj) {
                zzgpf zzgpfVar;
                char c;
                ConnectionType connectionType;
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT * FROM connection_type where address==?");
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, Node.ADDRESS);
                    int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "connection_type");
                    if (sQLiteStatementPrepare.step()) {
                        String text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                        String text2 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                        int iHashCode = text2.hashCode();
                        if (iHashCode == -812190629) {
                            if (text2.equals("RESTRICTED")) {
                                c = 2;
                            }
                            if (c == 0) {
                            }
                            zzgpfVar = new zzgpf(text, connectionType);
                        } else if (iHashCode != -346096591) {
                            c = (iHashCode == 882597322 && text2.equals("UNTETHERED")) ? (char) 1 : (char) 65535;
                            if (c == 0) {
                                connectionType = ConnectionType.TETHERED;
                            } else if (c == 1) {
                                connectionType = ConnectionType.UNTETHERED;
                            } else {
                                if (c != 2) {
                                    throw new IllegalArgumentException("Can't convert value to enum, unknown value: ".concat(text2));
                                }
                                connectionType = ConnectionType.RESTRICTED;
                            }
                            zzgpfVar = new zzgpf(text, connectionType);
                        } else {
                            if (text2.equals("TETHERED")) {
                                c = 0;
                            }
                            if (c == 0) {
                            }
                            zzgpfVar = new zzgpf(text, connectionType);
                        }
                    } else {
                        zzgpfVar = null;
                    }
                    sQLiteStatementPrepare.close();
                    return zzgpfVar;
                } catch (Throwable th) {
                    sQLiteStatementPrepare.close();
                    throw th;
                }
            }
        }, continuation);
    }

    @Override // com.google.android.gms.internal.wear_companion.zzgoy
    public final Object zzc(final List list, Continuation continuation) {
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM connection_type where address NOT IN (");
        StringUtil.appendPlaceholders(sb, list.size());
        sb.append(")");
        final String string = sb.toString();
        return DBUtil.performSuspending(this.zza, false, true, new Function1() { // from class: com.google.android.gms.internal.wear_companion.zzgpc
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

    public final /* synthetic */ Unit zzd(zzgpf zzgpfVar, SQLiteConnection sQLiteConnection) throws Exception {
        this.zzb.insert(sQLiteConnection, (SQLiteConnection) zzgpfVar);
        return Unit.INSTANCE;
    }
}
