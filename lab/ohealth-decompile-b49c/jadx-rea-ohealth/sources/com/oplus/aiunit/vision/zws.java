package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes4.dex */
public final class zws implements v1s {
    public final RoomDatabase a;
    public final EntityInsertAdapter b = new b7s(this);
    public final EntityInsertAdapter c = new acs(this);

    public zws(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    @Override // com.oplus.aiunit.vision.v1s
    public final Object a(final ihq ihqVar, Continuation continuation) {
        return DBUtil.performSuspending(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.gvs
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return this.i.c(ihqVar, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    @Override // com.oplus.aiunit.vision.v1s
    public final Object b(final trq trqVar, Continuation continuation) {
        return DBUtil.performSuspending(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.rgs
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                return this.i.d(trqVar, (SQLiteConnection) obj);
            }
        }, continuation);
    }

    public final /* synthetic */ Unit c(ihq ihqVar, SQLiteConnection sQLiteConnection) throws Exception {
        this.b.insert(sQLiteConnection, (SQLiteConnection) ihqVar);
        return Unit.INSTANCE;
    }

    public final /* synthetic */ Unit d(trq trqVar, SQLiteConnection sQLiteConnection) throws Exception {
        this.c.insert(sQLiteConnection, (SQLiteConnection) trqVar);
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.v1s
    public final Object zza(final String str, Continuation continuation) {
        return DBUtil.performSuspending(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.tks
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT `value` FROM bool_setting WHERE `path` = ?");
                boolean z = true;
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    Boolean boolValueOf = null;
                    if (sQLiteStatementPrepare.step()) {
                        Integer numValueOf = sQLiteStatementPrepare.isNull(0) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(0));
                        if (numValueOf != null) {
                            if (numValueOf.intValue() == 0) {
                                z = false;
                            }
                            boolValueOf = Boolean.valueOf(z);
                        }
                    }
                    return boolValueOf;
                } finally {
                    sQLiteStatementPrepare.close();
                }
            }
        }, continuation);
    }

    @Override // com.oplus.aiunit.vision.v1s
    public final Flow zzb(final String str) {
        Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.fos
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT `value` FROM bool_setting WHERE `path` = ?");
                boolean z = true;
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    Boolean boolValueOf = null;
                    if (sQLiteStatementPrepare.step()) {
                        Integer numValueOf = sQLiteStatementPrepare.isNull(0) ? null : Integer.valueOf((int) sQLiteStatementPrepare.getLong(0));
                        if (numValueOf != null) {
                            if (numValueOf.intValue() == 0) {
                                z = false;
                            }
                            boolValueOf = Boolean.valueOf(z);
                        }
                    }
                    return boolValueOf;
                } finally {
                    sQLiteStatementPrepare.close();
                }
            }
        };
        return FlowUtil.createFlow(this.a, false, new String[]{"bool_setting"}, function1);
    }

    @Override // com.oplus.aiunit.vision.v1s
    public final Object zzc(final String str, Continuation continuation) {
        return DBUtil.performSuspending(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.wqs
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT `value` FROM int_setting WHERE `path` = ?");
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    Integer numValueOf = null;
                    if (sQLiteStatementPrepare.step() && !sQLiteStatementPrepare.isNull(0)) {
                        numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(0));
                    }
                    return numValueOf;
                } finally {
                    sQLiteStatementPrepare.close();
                }
            }
        }, continuation);
    }

    @Override // com.oplus.aiunit.vision.v1s
    public final Flow zzd(final String str) {
        Function1 function1 = new Function1() { // from class: com.oplus.aiunit.vision.rts
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Object invoke(Object obj) {
                SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT `value` FROM int_setting WHERE `path` = ?");
                try {
                    sQLiteStatementPrepare.mo4747bindText(1, str);
                    Integer numValueOf = null;
                    if (sQLiteStatementPrepare.step() && !sQLiteStatementPrepare.isNull(0)) {
                        numValueOf = Integer.valueOf((int) sQLiteStatementPrepare.getLong(0));
                    }
                    return numValueOf;
                } finally {
                    sQLiteStatementPrepare.close();
                }
            }
        };
        return FlowUtil.createFlow(this.a, false, new String[]{"int_setting"}, function1);
    }
}
