package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.baselib.database.ITapDatabase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJ;\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u00042\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u001a\u0010\u001bJE\u0010 \u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b\"\u0004\b\u0000\u0010\u001c2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J;\u0010\"\u001a\u00020\u0016\"\u0004\b\u0000\u0010\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010#JO\u0010&\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\b\"\u0004\b\u0000\u0010\u001c2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010\u001e2\b\u0010%\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b&\u0010'J+\u0010,\u001a\u00020+2\u0006\u0010(\u001a\u00020\u00102\b\u0010)\u001a\u0004\u0018\u00010\u00142\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b,\u0010-J1\u00101\u001a\u0004\u0018\u00010\u00012\u0006\u0010/\u001a\u00020.2\b\u0010)\u001a\u0004\u0018\u00010\u00142\f\u00100\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0012H\u0002¢\u0006\u0004\b1\u00102¨\u00063"}, d2 = {"Lcom/oplus/aiunit/vision/f75;", "", "<init>", "()V", "Lcom/oplus/aiunit/vision/zq9;", "parser", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db", "", "entityList", "Lcom/heytap/baselib/database/ITapDatabase$InsertType;", "insertType", "", "", "e", "(Lcom/oplus/aiunit/vision/zq9;Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/util/List;Lcom/heytap/baselib/database/ITapDatabase$InsertType;)[Ljava/lang/Long;", "Landroid/content/ContentValues;", "values", "Ljava/lang/Class;", "classType", "", "whereClause", "", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/oplus/aiunit/vision/zq9;Landroidx/sqlite/db/SupportSQLiteDatabase;Landroid/content/ContentValues;Ljava/lang/Class;Ljava/lang/String;)I", "dbClass", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/oplus/aiunit/vision/zq9;Ljava/lang/Class;Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/lang/String;)I", ExifInterface.GPS_DIRECTION_TRUE, "type", "Lcom/oplus/aiunit/vision/s5f;", "param", "b", "(Lcom/oplus/aiunit/vision/zq9;Ljava/lang/Class;Landroidx/sqlite/db/SupportSQLiteDatabase;Lcom/oplus/aiunit/vision/s5f;)Ljava/util/List;", "g", "(Lcom/oplus/aiunit/vision/zq9;Ljava/lang/Class;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteDatabase;)I", "queryParam", "sql", "c", "(Lcom/oplus/aiunit/vision/zq9;Ljava/lang/Class;Landroidx/sqlite/db/SupportSQLiteDatabase;Lcom/oplus/aiunit/vision/s5f;Ljava/lang/String;)Ljava/util/List;", "contentValues", "columnName", "value", "", "f", "(Landroid/content/ContentValues;Ljava/lang/String;Ljava/lang/Object;)V", "Landroid/database/Cursor;", "cursor", "columnType", "d", "(Landroid/database/Cursor;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "TapDatabase"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class f75 {
    public static final f75 a = new f75();

    public final int a(@NotNull zq9 parser, @NotNull Class<?> dbClass, @NotNull SupportSQLiteDatabase db, @Nullable String whereClause) {
        Intrinsics.checkParameterIsNotNull(parser, "parser");
        Intrinsics.checkParameterIsNotNull(dbClass, "dbClass");
        Intrinsics.checkParameterIsNotNull(db, "db");
        String strE = parser.e(dbClass);
        if (TextUtils.isEmpty(strE)) {
            return 0;
        }
        return db.delete(strE, whereClause, null);
    }

    @Nullable
    public final <T> List<T> b(@Nullable zq9 parser, @NotNull Class<T> type, @NotNull SupportSQLiteDatabase db, @Nullable s5f param) {
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(db, "db");
        if (parser == null) {
            return null;
        }
        return c(parser, type, db, param == null ? new s5f(false, null, null, null, null, null, null, null, 255, null) : param, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final <T> List<T> c(zq9 parser, Class<T> type, SupportSQLiteDatabase db, s5f queryParam, String sql) throws Throwable {
        Throwable th;
        Exception exc;
        Cursor cursorQuery;
        Object objD;
        Map<String, y65> mapC = parser.c(type);
        Cursor cursor = null;
        if (mapC == null) {
            return null;
        }
        try {
            if (queryParam == null) {
                cursorQuery = db.query(sql);
            } else {
                SupportSQLiteQueryBuilder supportSQLiteQueryBuilderBuilder = SupportSQLiteQueryBuilder.builder(parser.e(type));
                if (queryParam.getIsDistinct()) {
                    supportSQLiteQueryBuilderBuilder.distinct();
                }
                supportSQLiteQueryBuilderBuilder.columns(queryParam.getColumns());
                supportSQLiteQueryBuilderBuilder.selection(queryParam.getSelection(), queryParam.getSelectionArgs());
                supportSQLiteQueryBuilderBuilder.groupBy(queryParam.getGroupBy());
                supportSQLiteQueryBuilderBuilder.having(queryParam.getHaving());
                supportSQLiteQueryBuilderBuilder.orderBy(queryParam.getOrderBy());
                supportSQLiteQueryBuilderBuilder.limit(queryParam.getLimit());
                cursorQuery = db.query(supportSQLiteQueryBuilderBuilder.create());
            }
            if (cursorQuery != null) {
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            Set<Map.Entry<String, y65>> setEntrySet = mapC.entrySet();
                            ArrayList arrayList = new ArrayList();
                            do {
                                brg brgVar = brg.f;
                                Object objE = brgVar.e(type);
                                if (objE != null && (objD = d(cursorQuery, "_id", Long.TYPE)) != null) {
                                    if (type == null) {
                                        throw new TypeCastException("null cannot be cast to non-null type java.lang.Class<*>");
                                    }
                                    brgVar.f(type, "_id", objE, objD);
                                    for (Map.Entry<String, y65> entry : setEntrySet) {
                                        String key = entry.getKey();
                                        y65 value = entry.getValue();
                                        Object objD2 = d(cursorQuery, value.getColumnName(), value.c());
                                        if (objD2 != null) {
                                            brg.f.f(type, key, objE, objD2);
                                        }
                                    }
                                    arrayList.add(objE);
                                }
                            } while (cursorQuery.moveToNext());
                            cursorQuery.close();
                            return arrayList;
                        }
                    } catch (Exception e) {
                        exc = e;
                        gjm.b(gjm.b, null, null, exc, 3, null);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        throw th;
                    }
                    cursor.close();
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        } catch (Exception e2) {
            exc = e2;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
            }
        }
    }

    public final Object d(Cursor cursor, String columnName, Class<?> columnType) {
        int columnIndex;
        Class cls;
        List listEmptyList;
        try {
            columnIndex = cursor.getColumnIndex(columnName);
            cls = Integer.TYPE;
        } catch (Exception e) {
            gjm.b(gjm.b, null, null, e, 3, null);
        }
        if (!Intrinsics.areEqual(cls, columnType) && !Intrinsics.areEqual(cls, columnType)) {
            Class cls2 = Long.TYPE;
            if (!Intrinsics.areEqual(cls2, columnType) && !Intrinsics.areEqual(cls2, columnType)) {
                Class cls3 = Double.TYPE;
                if (!Intrinsics.areEqual(cls3, columnType) && !Intrinsics.areEqual(cls3, columnType)) {
                    Class cls4 = Float.TYPE;
                    if (!Intrinsics.areEqual(cls4, columnType) && !Intrinsics.areEqual(cls4, columnType)) {
                        if (Intrinsics.areEqual(String.class, columnType)) {
                            return cursor.getString(columnIndex);
                        }
                        Class cls5 = Boolean.TYPE;
                        boolean z = true;
                        if (!Intrinsics.areEqual(cls5, columnType) && !Intrinsics.areEqual(cls5, columnType)) {
                            if (Intrinsics.areEqual(byte[].class, columnType)) {
                                return cursor.getBlob(columnIndex);
                            }
                            if (Intrinsics.areEqual(List.class, columnType)) {
                                String data = cursor.getString(columnIndex);
                                if (TextUtils.isEmpty(data)) {
                                    return null;
                                }
                                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                                List<String> listSplit = new Regex(";").split(data, 0);
                                if (listSplit.isEmpty()) {
                                    listEmptyList = CollectionsKt.emptyList();
                                } else {
                                    ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                                    while (listIterator.hasPrevious()) {
                                        if (listIterator.previous().length() != 0) {
                                            listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                                            break;
                                        }
                                    }
                                    listEmptyList = CollectionsKt.emptyList();
                                }
                                Object[] array = listEmptyList.toArray(new String[0]);
                                if (array == null) {
                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                                }
                                String[] strArr = (String[]) array;
                                return CollectionsKt.listOf(Arrays.copyOf(strArr, strArr.length));
                            }
                            return null;
                        }
                        if (cursor.getInt(columnIndex) != 1) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    }
                    return Float.valueOf(cursor.getFloat(columnIndex));
                }
                return Double.valueOf(cursor.getDouble(columnIndex));
            }
            return Long.valueOf(cursor.getLong(columnIndex));
        }
        return Integer.valueOf(cursor.getInt(columnIndex));
    }

    @Nullable
    public final Long[] e(@NotNull zq9 parser, @NotNull SupportSQLiteDatabase db, @NotNull List<?> entityList, @NotNull ITapDatabase.InsertType insertType) {
        long jInsert;
        Intrinsics.checkParameterIsNotNull(parser, "parser");
        Intrinsics.checkParameterIsNotNull(db, "db");
        Intrinsics.checkParameterIsNotNull(entityList, "entityList");
        Intrinsics.checkParameterIsNotNull(insertType, "insertType");
        if (entityList.isEmpty()) {
            return null;
        }
        int i = 0;
        Object obj = entityList.get(0);
        if (obj != null) {
            Class<?> cls = obj.getClass();
            Map<String, y65> mapC = parser.c(cls);
            String strE = parser.e(cls);
            if (mapC != null && !TextUtils.isEmpty(strE)) {
                Set<Map.Entry<String, y65>> setEntrySet = mapC.entrySet();
                int size = entityList.size();
                Long[] lArr = new Long[size];
                for (int i2 = 0; i2 < size; i2++) {
                    lArr[i2] = -1L;
                }
                try {
                    for (Object obj2 : entityList) {
                        ContentValues contentValues = new ContentValues();
                        for (Map.Entry<String, y65> entry : setEntrySet) {
                            if (obj2 != null) {
                                String key = entry.getKey();
                                f(contentValues, entry.getValue().getColumnName(), brg.f.c(cls, key, obj2));
                            }
                        }
                        int i3 = e75.$EnumSwitchMapping$0[insertType.ordinal()];
                        if (i3 == 1) {
                            jInsert = db.insert(strE, 4, contentValues);
                        } else {
                            if (i3 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            jInsert = db.insert(strE, 5, contentValues);
                        }
                        lArr[i] = Long.valueOf(jInsert);
                        i++;
                    }
                } catch (Exception e) {
                    gjm.b(gjm.b, null, null, e, 3, null);
                }
                return lArr;
            }
        }
        return null;
    }

    public final void f(ContentValues contentValues, String columnName, Object value) {
        if (value == null) {
            return;
        }
        try {
            if (value instanceof Long) {
                contentValues.put(columnName, (Long) value);
                return;
            }
            if (value instanceof Integer) {
                contentValues.put(columnName, (Integer) value);
                return;
            }
            if (value instanceof Double) {
                contentValues.put(columnName, (Double) value);
                return;
            }
            if (value instanceof Float) {
                contentValues.put(columnName, (Float) value);
                return;
            }
            if (value instanceof String) {
                contentValues.put(columnName, (String) value);
                return;
            }
            if (value instanceof Boolean) {
                contentValues.put(columnName, (Boolean) value);
                return;
            }
            if (value instanceof byte[]) {
                contentValues.put(columnName, (byte[]) value);
                return;
            }
            if (value instanceof List) {
                List list = (List) value;
                StringBuilder sb = new StringBuilder();
                int size = list.size();
                Iterator it = list.iterator();
                int i = 0;
                while (it.hasNext()) {
                    i++;
                    sb.append(it.next());
                    if (i < size) {
                        sb.append(";");
                    }
                }
                contentValues.put(columnName, sb.toString());
            }
        } catch (Exception e) {
            gjm.b(gjm.b, null, null, e, 3, null);
        }
    }

    public final <T> int g(@NotNull zq9 parser, @NotNull Class<T> type, @Nullable String whereClause, @NotNull SupportSQLiteDatabase db) {
        Intrinsics.checkParameterIsNotNull(parser, "parser");
        Intrinsics.checkParameterIsNotNull(type, "type");
        Intrinsics.checkParameterIsNotNull(db, "db");
        String str = "select count(*) from " + parser.e(type) + " where " + whereClause;
        Cursor cursorQuery = null;
        int i = -1;
        try {
            try {
                cursorQuery = db.query(str);
                if (cursorQuery != null && cursorQuery.moveToFirst()) {
                    i = cursorQuery.getInt(0);
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return i;
            } catch (Exception e) {
                gjm.b(gjm.b, null, null, e, 3, null);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return -1;
            }
        } finally {
        }
    }

    public final int h(@NotNull zq9 parser, @NotNull SupportSQLiteDatabase db, @NotNull ContentValues values, @NotNull Class<?> classType, @Nullable String whereClause) {
        Intrinsics.checkParameterIsNotNull(parser, "parser");
        Intrinsics.checkParameterIsNotNull(db, "db");
        Intrinsics.checkParameterIsNotNull(values, "values");
        Intrinsics.checkParameterIsNotNull(classType, "classType");
        String strE = parser.e(classType);
        if (TextUtils.isEmpty(strE)) {
            return 0;
        }
        try {
            db.update(strE, 5, values, whereClause, null);
        } catch (Exception e) {
            gjm.b(gjm.b, null, null, e, 3, null);
        }
        return 0;
    }
}
