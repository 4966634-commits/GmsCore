package net.zetetic.database.sqlcipher;

/* loaded from: classes12.dex */
public interface SQLiteTransactionListener {
    void onBegin();

    void onCommit();

    void onRollback();
}
