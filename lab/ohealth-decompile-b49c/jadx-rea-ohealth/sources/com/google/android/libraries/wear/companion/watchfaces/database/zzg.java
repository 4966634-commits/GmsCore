package com.google.android.libraries.wear.companion.watchfaces.database;

import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
final /* synthetic */ class zzg implements Function1 {
    static final /* synthetic */ zzg zza = new zzg();

    private /* synthetic */ zzg() {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) {
        Boolean boolValueOf;
        SQLiteStatement sQLiteStatementPrepare = ((SQLiteConnection) obj).prepare("SELECT EXISTS (SELECT 1 FROM StyleSchemaEntity)");
        try {
            if (sQLiteStatementPrepare.step()) {
                boolValueOf = Boolean.valueOf(((int) sQLiteStatementPrepare.getLong(0)) != 0);
            } else {
                boolValueOf = Boolean.FALSE;
            }
            sQLiteStatementPrepare.close();
            return boolValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }
}
