package com.heytap.baselib.database;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.os.Looper;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory;
import com.heytap.baselib.database.ITapDatabase;
import com.heytap.baselib.database.utils.SQLiteDowngradeException;
import com.oplus.aiunit.vision.ar9;
import com.oplus.aiunit.vision.f75;
import com.oplus.aiunit.vision.gjm;
import com.oplus.aiunit.vision.hkm;
import com.oplus.aiunit.vision.s5f;
import com.oplus.aiunit.vision.v65;
import com.oplus.aiunit.vision.z65;
import com.oplus.aiunit.vision.zq9;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \u001b2\u00020\u0001:\u00036\u000e!B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r\"\u0004\b\u0000\u0010\b2\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\u00020\u00122\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\r2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\u001f\u0010 J%\u0010!\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\u0010H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020$2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020$H\u0002¢\u0006\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010.R\u0017\u00104\u001a\u0002008\u0006¢\u0006\f\n\u0004\b!\u00101\u001a\u0004\b2\u00103R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u00105¨\u00067"}, d2 = {"Lcom/heytap/baselib/database/TapDatabase;", "Lcom/heytap/baselib/database/ITapDatabase;", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/z65;", "dbConfig", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/z65;)V", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/s5f;", "queryParam", "Ljava/lang/Class;", "classType", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/s5f;Ljava/lang/Class;)Ljava/util/List;", "", "whereClause", "", "k", "(Ljava/lang/Class;Ljava/lang/String;)I", "", "entityList", "Lcom/heytap/baselib/database/ITapDatabase$InsertType;", "insertType", "", "", "e", "(Ljava/util/List;Lcom/heytap/baselib/database/ITapDatabase$InsertType;)[Ljava/lang/Long;", "Landroid/content/ContentValues;", "values", "c", "(Landroid/content/ContentValues;Ljava/lang/String;Ljava/lang/Class;)I", "b", "(Ljava/lang/String;Ljava/lang/Class;)I", "sql", "", "d", "(Ljava/lang/String;)V", "Lcom/oplus/aiunit/vision/ar9;", "callback", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lcom/oplus/aiunit/vision/ar9;)V", CmcdData.STREAMING_FORMAT_HLS, "()V", "Lcom/oplus/aiunit/vision/zq9;", "Lcom/oplus/aiunit/vision/zq9;", "mParser", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "j", "()Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "mDbHelper", "Lcom/oplus/aiunit/vision/z65;", "Callback", "TapDatabase"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public class TapDatabase implements ITapDatabase {

    /* renamed from: a, reason: from kotlin metadata */
    public final zq9 mParser;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final SupportSQLiteOpenHelper mDbHelper;

    /* renamed from: c, reason: from kotlin metadata */
    public z65 dbConfig;

    @NotNull
    public static final Lazy d = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<ExecutorService>() { // from class: com.heytap.baselib.database.TapDatabase$Companion$sExecutor$2
        @Override // kotlin.jvm.functions.Function0
        public final ExecutorService invoke() {
            return Executors.newSingleThreadExecutor();
        }
    });

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0096\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\"\u0010\t\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0016J \u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¨\u0006\r"}, d2 = {"Lcom/heytap/baselib/database/TapDatabase$Callback;", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$Callback;", "version", "", "(Lcom/heytap/baselib/database/TapDatabase;I)V", "onCreate", "", "db", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "onDowngrade", "oldVersion", "newVersion", "onUpgrade", "TapDatabase"}, k = 1, mv = {1, 1, 16})
    public class Callback extends SupportSQLiteOpenHelper.Callback {
        public Callback(int i) {
            super(i);
        }

        @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
        public void onCreate(@NotNull SupportSQLiteDatabase db) {
            Intrinsics.checkParameterIsNotNull(db, "db");
            String[] strArrF = TapDatabase.this.mParser.f();
            if (strArrF != null) {
                for (String str : strArrF) {
                    try {
                        db.execSQL(str);
                    } catch (Exception e) {
                        gjm.b(gjm.b, null, null, e, 3, null);
                    }
                }
            }
            String[] strArrD = TapDatabase.this.mParser.d();
            if (strArrD != null) {
                for (String str2 : strArrD) {
                    try {
                        db.execSQL(str2);
                    } catch (Exception e2) {
                        gjm.b(gjm.b, null, null, e2, 3, null);
                    }
                }
            }
        }

        @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
        public void onDowngrade(@Nullable SupportSQLiteDatabase db, int oldVersion, int newVersion) {
            TapDatabase.this.dbConfig.getMDowngradeCallback().a(db, oldVersion, newVersion);
        }

        @Override // androidx.sqlite.db.SupportSQLiteOpenHelper.Callback
        public void onUpgrade(@NotNull SupportSQLiteDatabase db, int oldVersion, int newVersion) {
            String[] strArrB;
            Intrinsics.checkParameterIsNotNull(db, "db");
            if (oldVersion < newVersion && (strArrB = TapDatabase.this.mParser.b(oldVersion)) != null) {
                for (String str : strArrB) {
                    try {
                        db.execSQL(str);
                    } catch (Exception e) {
                        gjm.b(gjm.b, null, null, e, 3, null);
                    }
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\r\"\u0004\b\u0000\u0010\b2\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\u001f\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u001aH\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010&¨\u0006'"}, d2 = {"Lcom/heytap/baselib/database/TapDatabase$b;", "Lcom/heytap/baselib/database/ITapDatabase;", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "mDb", "Lcom/oplus/aiunit/vision/zq9;", "mParser", "<init>", "(Lcom/heytap/baselib/database/TapDatabase;Landroidx/sqlite/db/SupportSQLiteDatabase;Lcom/oplus/aiunit/vision/zq9;)V", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/oplus/aiunit/vision/s5f;", "queryParam", "Ljava/lang/Class;", "classType", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/s5f;Ljava/lang/Class;)Ljava/util/List;", "", "entityList", "Lcom/heytap/baselib/database/ITapDatabase$InsertType;", "insertType", "", "", "e", "(Ljava/util/List;Lcom/heytap/baselib/database/ITapDatabase$InsertType;)[Ljava/lang/Long;", "Landroid/content/ContentValues;", "values", "", "whereClause", "", "c", "(Landroid/content/ContentValues;Ljava/lang/String;Ljava/lang/Class;)I", "b", "(Ljava/lang/String;Ljava/lang/Class;)I", "sql", "", "d", "(Ljava/lang/String;)V", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "Lcom/oplus/aiunit/vision/zq9;", "TapDatabase"}, k = 1, mv = {1, 4, 0})
    public final class b implements ITapDatabase {

        /* renamed from: a, reason: from kotlin metadata */
        public final SupportSQLiteDatabase mDb;

        /* renamed from: b, reason: from kotlin metadata */
        public final zq9 mParser;
        public final /* synthetic */ TapDatabase c;

        public b(@NotNull TapDatabase tapDatabase, @NotNull SupportSQLiteDatabase mDb, zq9 mParser) {
            Intrinsics.checkParameterIsNotNull(mDb, "mDb");
            Intrinsics.checkParameterIsNotNull(mParser, "mParser");
            this.c = tapDatabase;
            this.mDb = mDb;
            this.mParser = mParser;
        }

        @Override // com.heytap.baselib.database.ITapDatabase
        @Nullable
        public <T> List<T> a(@NotNull s5f queryParam, @NotNull Class<T> classType) {
            Intrinsics.checkParameterIsNotNull(queryParam, "queryParam");
            Intrinsics.checkParameterIsNotNull(classType, "classType");
            return f75.a.b(this.mParser, classType, this.mDb, queryParam);
        }

        @Override // com.heytap.baselib.database.ITapDatabase
        public int b(@Nullable String whereClause, @NotNull Class<?> classType) {
            Intrinsics.checkParameterIsNotNull(classType, "classType");
            return f75.a.a(this.mParser, classType, this.mDb, whereClause);
        }

        @Override // com.heytap.baselib.database.ITapDatabase
        public int c(@NotNull ContentValues values, @Nullable String whereClause, @NotNull Class<?> classType) {
            Intrinsics.checkParameterIsNotNull(values, "values");
            Intrinsics.checkParameterIsNotNull(classType, "classType");
            return f75.a.h(this.mParser, this.mDb, values, classType, whereClause);
        }

        @Override // com.heytap.baselib.database.ITapDatabase
        public void d(@NotNull String sql) {
            Intrinsics.checkParameterIsNotNull(sql, "sql");
            try {
                this.mDb.execSQL(sql);
            } catch (Exception e) {
                gjm.b(gjm.b, null, null, e, 3, null);
            }
        }

        @Override // com.heytap.baselib.database.ITapDatabase
        @Nullable
        public Long[] e(@NotNull List<? extends Object> entityList, @NotNull ITapDatabase.InsertType insertType) {
            Intrinsics.checkParameterIsNotNull(entityList, "entityList");
            Intrinsics.checkParameterIsNotNull(insertType, "insertType");
            return f75.a.e(this.mParser, this.mDb, entityList, insertType);
        }
    }

    public TapDatabase(@NotNull Context context, @NotNull z65 dbConfig) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(dbConfig, "dbConfig");
        this.dbConfig = dbConfig;
        v65 v65Var = new v65();
        this.mParser = v65Var;
        context = context instanceof Activity ? ((Activity) context).getApplicationContext() : context;
        v65Var.a(this.dbConfig.b());
        SupportSQLiteOpenHelper supportSQLiteOpenHelperCreate = new FrameworkSQLiteOpenHelperFactory().create(SupportSQLiteOpenHelper.Configuration.builder(context).name(this.dbConfig.getDbName()).callback(new Callback(this.dbConfig.getDbVersion())).build());
        Intrinsics.checkExpressionValueIsNotNull(supportSQLiteOpenHelperCreate, "factory.create(\n        …       .build()\n        )");
        this.mDbHelper = supportSQLiteOpenHelperCreate;
    }

    @Override // com.heytap.baselib.database.ITapDatabase
    @Nullable
    public <T> List<T> a(@NotNull s5f queryParam, @NotNull Class<T> classType) {
        Intrinsics.checkParameterIsNotNull(queryParam, "queryParam");
        Intrinsics.checkParameterIsNotNull(classType, "classType");
        h();
        try {
            SupportSQLiteDatabase db = this.mDbHelper.getReadableDatabase();
            f75 f75Var = f75.a;
            zq9 zq9Var = this.mParser;
            Intrinsics.checkExpressionValueIsNotNull(db, "db");
            return f75Var.b(zq9Var, classType, db, queryParam);
        } catch (Exception e) {
            if (e instanceof SQLiteDowngradeException) {
                throw e;
            }
            gjm.b(gjm.b, null, null, e, 3, null);
            return null;
        }
    }

    @Override // com.heytap.baselib.database.ITapDatabase
    public int b(@Nullable String whereClause, @NotNull Class<?> classType) throws Exception {
        Intrinsics.checkParameterIsNotNull(classType, "classType");
        h();
        try {
            SupportSQLiteDatabase db = this.mDbHelper.getWritableDatabase();
            f75 f75Var = f75.a;
            zq9 zq9Var = this.mParser;
            Intrinsics.checkExpressionValueIsNotNull(db, "db");
            f75Var.a(zq9Var, classType, db, whereClause);
            return 0;
        } catch (Exception e) {
            if (e instanceof SQLiteDowngradeException) {
                throw e;
            }
            gjm.b(gjm.b, null, null, e, 3, null);
            return 0;
        }
    }

    @Override // com.heytap.baselib.database.ITapDatabase
    public int c(@NotNull ContentValues values, @Nullable String whereClause, @NotNull Class<?> classType) throws Exception {
        Intrinsics.checkParameterIsNotNull(values, "values");
        Intrinsics.checkParameterIsNotNull(classType, "classType");
        h();
        try {
            SupportSQLiteDatabase db = this.mDbHelper.getWritableDatabase();
            f75 f75Var = f75.a;
            zq9 zq9Var = this.mParser;
            Intrinsics.checkExpressionValueIsNotNull(db, "db");
            f75Var.h(zq9Var, db, values, classType, whereClause);
            return 0;
        } catch (Exception e) {
            if (e instanceof SQLiteDowngradeException) {
                throw e;
            }
            gjm.b(gjm.b, null, null, e, 3, null);
            return 0;
        }
    }

    @Override // com.heytap.baselib.database.ITapDatabase
    public void d(@NotNull String sql) throws Exception {
        Intrinsics.checkParameterIsNotNull(sql, "sql");
        h();
        try {
            this.mDbHelper.getWritableDatabase().execSQL(sql);
        } catch (Exception e) {
            if (e instanceof SQLiteDowngradeException) {
                throw e;
            }
            gjm.b(gjm.b, null, null, e, 3, null);
        }
    }

    @Override // com.heytap.baselib.database.ITapDatabase
    @Nullable
    public Long[] e(@NotNull List<? extends Object> entityList, @NotNull ITapDatabase.InsertType insertType) throws Exception {
        Intrinsics.checkParameterIsNotNull(entityList, "entityList");
        Intrinsics.checkParameterIsNotNull(insertType, "insertType");
        h();
        try {
            SupportSQLiteDatabase db = this.mDbHelper.getWritableDatabase();
            f75 f75Var = f75.a;
            zq9 zq9Var = this.mParser;
            Intrinsics.checkExpressionValueIsNotNull(db, "db");
            return f75Var.e(zq9Var, db, entityList, insertType);
        } catch (Exception e) {
            if (e instanceof SQLiteDowngradeException) {
                throw e;
            }
            gjm.b(gjm.b, null, null, e, 3, null);
            return null;
        }
    }

    public final void h() {
        if (this.dbConfig.getMainIOCheck() && Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
            throw new RuntimeException("should not run sqlite on main thread");
        }
    }

    public void i(@NotNull ar9 callback) {
        Intrinsics.checkParameterIsNotNull(callback, "callback");
        SupportSQLiteDatabase writableDatabase = null;
        try {
            try {
                writableDatabase = this.mDbHelper.getWritableDatabase();
                if (writableDatabase != null) {
                    writableDatabase.beginTransaction();
                    if (callback.a(new b(this, writableDatabase, this.mParser))) {
                        writableDatabase.setTransactionSuccessful();
                    }
                }
                if (writableDatabase != null) {
                    hkm.a(writableDatabase);
                }
            } catch (Exception e) {
                if (e instanceof SQLiteDowngradeException) {
                    throw e;
                }
                gjm.b(gjm.b, null, null, e, 3, null);
                if (writableDatabase != null) {
                    hkm.a(writableDatabase);
                }
            }
        } finally {
        }
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final SupportSQLiteOpenHelper getMDbHelper() {
        return this.mDbHelper;
    }

    public int k(@NotNull Class<?> classType, @Nullable String whereClause) throws Exception {
        Intrinsics.checkParameterIsNotNull(classType, "classType");
        h();
        try {
            SupportSQLiteDatabase db = this.mDbHelper.getReadableDatabase();
            f75 f75Var = f75.a;
            zq9 zq9Var = this.mParser;
            Intrinsics.checkExpressionValueIsNotNull(db, "db");
            return f75Var.g(zq9Var, classType, whereClause, db);
        } catch (Exception e) {
            if (e instanceof SQLiteDowngradeException) {
                throw e;
            }
            gjm.b(gjm.b, null, null, e, 3, null);
            return 0;
        }
    }
}
