package com.heytap.health.watch.music.transfer.db;

import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.accessory.pair.provider.ProtocolEventManager;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.watch.music.transfer.db.MusicDao_Impl;
import com.oplus.aiunit.vision.jmc;
import com.oplus.aiunit.vision.wmc;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001f2\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0012\u001a\u0014\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0018R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001d¨\u0006 "}, d2 = {"Lcom/heytap/health/watch/music/transfer/db/MusicDao_Impl;", "Lcom/oplus/aiunit/vision/jmc;", "Landroidx/room/RoomDatabase;", "__db", "<init>", "(Landroidx/room/RoomDatabase;)V", "", "Lcom/oplus/aiunit/vision/wmc;", "musicInfoBeanList", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/util/List;)V", "musicInfoBean", "c", "(Lcom/oplus/aiunit/vision/wmc;)V", "", "macAddress", "Landroidx/lifecycle/LiveData;", "b", "(Ljava/lang/String;)Landroidx/lifecycle/LiveData;", "query", "(Ljava/lang/String;)Ljava/util/List;", "e", "(Ljava/lang/String;)V", "Landroidx/room/RoomDatabase;", "Landroidx/room/EntityInsertAdapter;", "Landroidx/room/EntityInsertAdapter;", "__insertAdapterOfMusicInfoBean", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "Landroidx/room/EntityDeleteOrUpdateAdapter;", "__deleteAdapterOfMusicInfoBean", "d", "music_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class MusicDao_Impl implements jmc {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final RoomDatabase __db;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final EntityInsertAdapter<wmc> __insertAdapterOfMusicInfoBean;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EntityDeleteOrUpdateAdapter<wmc> __deleteAdapterOfMusicInfoBean;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/heytap/health/watch/music/transfer/db/MusicDao_Impl$a;", "", "<init>", "()V", "", "Lkotlin/reflect/KClass;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/List;", "music_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watch.music.transfer.db.MusicDao_Impl$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<KClass<?>> a() {
            return CollectionsKt.emptyList();
        }

        public Companion() {
        }
    }

    public MusicDao_Impl(@NotNull RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfMusicInfoBean = new EntityInsertAdapter<wmc>() { // from class: com.heytap.health.watch.music.transfer.db.MusicDao_Impl.1
            @Override // androidx.room.EntityInsertAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, wmc entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo4745bindLong(1, entity.a);
                String mMacAddress = entity.b;
                Intrinsics.checkNotNullExpressionValue(mMacAddress, "mMacAddress");
                statement.mo4747bindText(2, mMacAddress);
                statement.mo4745bindLong(3, entity.c);
                String str = entity.d;
                if (str == null) {
                    statement.mo4746bindNull(4);
                } else {
                    statement.mo4747bindText(4, str);
                }
                String mLimitTitle = entity.e;
                Intrinsics.checkNotNullExpressionValue(mLimitTitle, "mLimitTitle");
                statement.mo4747bindText(5, mLimitTitle);
                String str2 = entity.f;
                if (str2 == null) {
                    statement.mo4746bindNull(6);
                } else {
                    statement.mo4747bindText(6, str2);
                }
                String str3 = entity.g;
                if (str3 == null) {
                    statement.mo4746bindNull(7);
                } else {
                    statement.mo4747bindText(7, str3);
                }
                String str4 = entity.h;
                if (str4 == null) {
                    statement.mo4746bindNull(8);
                } else {
                    statement.mo4747bindText(8, str4);
                }
                statement.mo4745bindLong(9, entity.i);
                String str5 = entity.j;
                if (str5 == null) {
                    statement.mo4746bindNull(10);
                } else {
                    statement.mo4747bindText(10, str5);
                }
                String mLimitFileName = entity.k;
                Intrinsics.checkNotNullExpressionValue(mLimitFileName, "mLimitFileName");
                statement.mo4747bindText(11, mLimitFileName);
                String str6 = entity.l;
                if (str6 == null) {
                    statement.mo4746bindNull(12);
                } else {
                    statement.mo4747bindText(12, str6);
                }
            }

            @Override // androidx.room.EntityInsertAdapter
            public String createQuery() {
                return "INSERT OR REPLACE INTO `music_record` (`index`,`mac_address`,`_id`,`title`,`limit_title`,`artist`,`album`,`path`,`size`,`filename`,`limit_filename`,`folder`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
            }
        };
        this.__deleteAdapterOfMusicInfoBean = new EntityDeleteOrUpdateAdapter<wmc>() { // from class: com.heytap.health.watch.music.transfer.db.MusicDao_Impl.2
            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void bind(SQLiteStatement statement, wmc entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                String mMacAddress = entity.b;
                Intrinsics.checkNotNullExpressionValue(mMacAddress, "mMacAddress");
                statement.mo4747bindText(1, mMacAddress);
                statement.mo4745bindLong(2, entity.a);
            }

            @Override // androidx.room.EntityDeleteOrUpdateAdapter
            public String createQuery() {
                return "DELETE FROM `music_record` WHERE `mac_address` = ? AND `index` = ?";
            }
        };
    }

    public static final Unit j(String str, String str2, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            sQLiteStatementPrepare.step();
            sQLiteStatementPrepare.close();
            return Unit.INSTANCE;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final Unit k(MusicDao_Impl musicDao_Impl, wmc wmcVar, SQLiteConnection _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        musicDao_Impl.__deleteAdapterOfMusicInfoBean.handle(_connection, wmcVar);
        return Unit.INSTANCE;
    }

    public static final Unit l(MusicDao_Impl musicDao_Impl, List list, SQLiteConnection _connection) throws Exception {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        musicDao_Impl.__insertAdapterOfMusicInfoBean.insert(_connection, list);
        return Unit.INSTANCE;
    }

    public static final List m(String str, String str2, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "index");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, ProtocolEventManager.Event.MAC_ADDRESS);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthReviewPlan.TITLE);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "limit_title");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "artist");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "album");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "path");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "size");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "filename");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "limit_filename");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "folder");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                wmc wmcVar = new wmc();
                int i = columnIndexOrThrow12;
                ArrayList arrayList2 = arrayList;
                wmcVar.a = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow);
                wmcVar.b = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                wmcVar.c = sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    wmcVar.d = null;
                } else {
                    wmcVar.d = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                wmcVar.e = sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow6)) {
                    wmcVar.f = null;
                } else {
                    wmcVar.f = sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow7)) {
                    wmcVar.g = null;
                } else {
                    wmcVar.g = sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow8)) {
                    wmcVar.h = null;
                } else {
                    wmcVar.h = sQLiteStatementPrepare.getText(columnIndexOrThrow8);
                }
                wmcVar.i = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow10)) {
                    wmcVar.j = null;
                } else {
                    wmcVar.j = sQLiteStatementPrepare.getText(columnIndexOrThrow10);
                }
                wmcVar.k = sQLiteStatementPrepare.getText(columnIndexOrThrow11);
                if (sQLiteStatementPrepare.isNull(i)) {
                    wmcVar.l = null;
                } else {
                    wmcVar.l = sQLiteStatementPrepare.getText(i);
                }
                arrayList2.add(wmcVar);
                arrayList = arrayList2;
                columnIndexOrThrow12 = i;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static final List n(String str, String str2, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str2);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "index");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, ProtocolEventManager.Event.MAC_ADDRESS);
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBHealthReviewPlan.TITLE);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "limit_title");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "artist");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "album");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "path");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "size");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "filename");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "limit_filename");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "folder");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                wmc wmcVar = new wmc();
                int i = columnIndexOrThrow12;
                ArrayList arrayList2 = arrayList;
                wmcVar.a = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow);
                wmcVar.b = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                wmcVar.c = sQLiteStatementPrepare.getLong(columnIndexOrThrow3);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow4)) {
                    wmcVar.d = null;
                } else {
                    wmcVar.d = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                }
                wmcVar.e = sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow6)) {
                    wmcVar.f = null;
                } else {
                    wmcVar.f = sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow7)) {
                    wmcVar.g = null;
                } else {
                    wmcVar.g = sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                }
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow8)) {
                    wmcVar.h = null;
                } else {
                    wmcVar.h = sQLiteStatementPrepare.getText(columnIndexOrThrow8);
                }
                wmcVar.i = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9);
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow10)) {
                    wmcVar.j = null;
                } else {
                    wmcVar.j = sQLiteStatementPrepare.getText(columnIndexOrThrow10);
                }
                wmcVar.k = sQLiteStatementPrepare.getText(columnIndexOrThrow11);
                if (sQLiteStatementPrepare.isNull(i)) {
                    wmcVar.l = null;
                } else {
                    wmcVar.l = sQLiteStatementPrepare.getText(i);
                }
                arrayList2.add(wmcVar);
                arrayList = arrayList2;
                columnIndexOrThrow12 = i;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.jmc
    public void a(@Nullable final List<wmc> musicInfoBeanList) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.nmc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MusicDao_Impl.l(this.i, musicInfoBeanList, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.jmc
    @Nullable
    public LiveData<List<wmc>> b(@Nullable final String macAddress) {
        final String str = "SELECT * FROM music_record WHERE mac_address = ? ORDER BY `index` ASC";
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"music_record"}, false, new Function1() { // from class: com.oplus.aiunit.vision.lmc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MusicDao_Impl.m(str, macAddress, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.jmc
    public void c(@Nullable final wmc musicInfoBean) {
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.omc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MusicDao_Impl.k(this.i, musicInfoBean, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.jmc
    public void e(@Nullable final String macAddress) {
        final String str = "DELETE from music_record WHERE mac_address = ?";
        DBUtil.performBlocking(this.__db, false, true, new Function1() { // from class: com.oplus.aiunit.vision.mmc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MusicDao_Impl.j(str, macAddress, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.jmc
    @Nullable
    public List<wmc> query(@Nullable final String macAddress) {
        final String str = "SELECT * FROM music_record WHERE mac_address = ? ORDER BY `index` ASC";
        return (List) DBUtil.performBlocking(this.__db, true, false, new Function1() { // from class: com.oplus.aiunit.vision.kmc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MusicDao_Impl.n(str, macAddress, (SQLiteConnection) obj);
            }
        });
    }
}
