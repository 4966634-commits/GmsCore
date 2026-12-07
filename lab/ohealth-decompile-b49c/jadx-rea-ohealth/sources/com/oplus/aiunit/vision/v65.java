package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.room.util.TableInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.d4l;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\u0018\u0000 \u00172\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u0004\u0018\u00010\n2\f\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005H\u0002¢\u0006\u0004\b$\u0010\u0014J\u001f\u0010&\u001a\u0004\u0018\u00010\n2\f\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005H\u0002¢\u0006\u0004\b&\u0010\u0014J)\u0010)\u001a\u0004\u0018\u00010(2\f\u0010%\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00052\b\u0010'\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b)\u0010*J-\u0010,\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010+2\f\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b,\u0010-R$\u00100\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0004\u0012\u00020\u00190.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010/R0\u00102\u001a\u001e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0016010.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010/¨\u00063"}, d2 = {"Lcom/oplus/aiunit/vision/v65;", "Lcom/oplus/aiunit/vision/zq9;", "<init>", "()V", "", "Ljava/lang/Class;", "dbEntityClasses", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "([Ljava/lang/Class;)V", "", "f", "()[Ljava/lang/String;", "d", "", "oldVersion", "b", "(I)[Ljava/lang/String;", "clazz", "e", "(Ljava/lang/Class;)Ljava/lang/String;", "", "Lcom/oplus/aiunit/vision/y65;", "c", "(Ljava/lang/Class;)Ljava/util/Map;", "Lcom/oplus/aiunit/vision/j75;", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/Class;)Lcom/oplus/aiunit/vision/j75;", "Ljava/lang/reflect/Field;", DataCollection.FIELD, CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/reflect/Field;)Lcom/oplus/aiunit/vision/y65;", "fieldName", "g", "(Ljava/lang/String;)Ljava/lang/String;", "dbClass", "j", "columnType", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "defaultValue", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;", "", "k", "(Ljava/lang/Class;I)Ljava/util/List;", "Ljava/util/HashMap;", "Ljava/util/HashMap;", "mDbTableMap", "", "mDbColumnMap", "TapDatabase"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class v65 implements zq9 {

    /* renamed from: a, reason: from kotlin metadata */
    public final HashMap<Class<?>, j75> mDbTableMap = new HashMap<>();

    /* renamed from: b, reason: from kotlin metadata */
    public final HashMap<Class<?>, Map<String, y65>> mDbColumnMap = new HashMap<>();

    @Override // com.oplus.aiunit.vision.zq9
    public void a(@NotNull Class<?>[] dbEntityClasses) {
        y65 y65VarM;
        Intrinsics.checkParameterIsNotNull(dbEntityClasses, "dbEntityClasses");
        for (Class<?> cls : dbEntityClasses) {
            Field[] declaredFields = cls.getDeclaredFields();
            Intrinsics.checkExpressionValueIsNotNull(declaredFields, "dbEntity.declaredFields");
            j75 j75VarL = l(cls);
            if (j75VarL != null) {
                this.mDbTableMap.put(cls, j75VarL);
                for (Field field : declaredFields) {
                    if (field != null && (y65VarM = m(field)) != null) {
                        Map<String, y65> map = this.mDbColumnMap.get(cls);
                        if (map == null) {
                            map = new HashMap<>();
                            this.mDbColumnMap.put(cls, map);
                        }
                        String name = field.getName();
                        Intrinsics.checkExpressionValueIsNotNull(name, "dbField.name");
                        map.put(name, y65VarM);
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zq9
    @Nullable
    public String[] b(int oldVersion) {
        ArrayList arrayList = new ArrayList();
        Set<Map.Entry<Class<?>, j75>> setEntrySet = this.mDbTableMap.entrySet();
        Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "mDbTableMap.entries");
        for (Map.Entry<Class<?>, j75> entry : setEntrySet) {
            Class<?> key = entry.getKey();
            if (entry.getValue().getAddedVersion() > oldVersion) {
                String strJ = j(key);
                if (strJ != null) {
                    arrayList.add(strJ);
                }
            } else {
                List<String> listK = k(key, oldVersion);
                if (listK != null && !listK.isEmpty()) {
                    arrayList.addAll(listK);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @Override // com.oplus.aiunit.vision.zq9
    @Nullable
    public Map<String, y65> c(@NotNull Class<?> clazz) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        return this.mDbColumnMap.get(clazz);
    }

    @Override // com.oplus.aiunit.vision.zq9
    @Nullable
    public String[] d() {
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<Class<?>, j75>> it = this.mDbTableMap.entrySet().iterator();
        while (it.hasNext()) {
            j75 value = it.next().getValue();
            String tableName = value.getTableName();
            if (tableName != null) {
                z5a[] indices = value.getIndices();
                if (indices.length != 0) {
                    for (z5a z5aVar : indices) {
                        ArrayList arrayList2 = new ArrayList();
                        StringBuilder sb = new StringBuilder();
                        sb.append(TableInfo.Index.DEFAULT_PREFIX + tableName);
                        Intrinsics.checkExpressionValueIsNotNull(sb, "StringBuilder()\n        …end(\"index_${tableName}\")");
                        for (String str : z5aVar.value()) {
                            sb.append('_' + str);
                            arrayList2.add(str);
                        }
                        d4l.Companion companion = d4l.INSTANCE;
                        String string = sb.toString();
                        Intrinsics.checkExpressionValueIsNotNull(string, "indexNameBuilder.toString()");
                        String strA = companion.a(string, tableName, arrayList2);
                        if (strA != null) {
                            arrayList.add(strA);
                        }
                    }
                }
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @Override // com.oplus.aiunit.vision.zq9
    @Nullable
    public String e(@NotNull Class<?> clazz) {
        Intrinsics.checkParameterIsNotNull(clazz, "clazz");
        j75 j75Var = this.mDbTableMap.get(clazz);
        if (j75Var == null) {
            return null;
        }
        Intrinsics.checkExpressionValueIsNotNull(j75Var, "mDbTableMap[clazz] ?: return null");
        return j75Var.getTableName();
    }

    @Override // com.oplus.aiunit.vision.zq9
    @NotNull
    public String[] f() {
        ArrayList arrayList = new ArrayList();
        Set<Map.Entry<Class<?>, j75>> setEntrySet = this.mDbTableMap.entrySet();
        Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "mDbTableMap.entries");
        Iterator<Map.Entry<Class<?>, j75>> it = setEntrySet.iterator();
        while (it.hasNext()) {
            String strJ = j(it.next().getKey());
            if (strJ != null) {
                arrayList.add(strJ);
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final String g(String fieldName) {
        StringBuilder sb = new StringBuilder();
        int length = fieldName.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = fieldName.charAt(i);
            if (Character.isUpperCase(cCharAt)) {
                sb.append("_");
                sb.append(Character.toLowerCase(cCharAt));
            } else {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
        return string;
    }

    public final Object h(Class<?> columnType, String defaultValue) {
        Object objM4889constructorimpl;
        Object objM4889constructorimpl2;
        Object objM4889constructorimpl3;
        Object objM4889constructorimpl4;
        Object objM4889constructorimpl5;
        if (columnType == null || defaultValue == null || defaultValue.length() == 0 || StringsKt.isBlank(defaultValue)) {
            return null;
        }
        Class cls = Integer.TYPE;
        if (Intrinsics.areEqual(cls, columnType) || Intrinsics.areEqual(cls, columnType)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(Integer.valueOf(Integer.parseInt(defaultValue)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl)) {
                return null;
            }
            return objM4889constructorimpl;
        }
        Class cls2 = Long.TYPE;
        if (Intrinsics.areEqual(cls2, columnType) || Intrinsics.areEqual(cls2, columnType)) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                objM4889constructorimpl2 = Result.m4889constructorimpl(Long.valueOf(Long.parseLong(defaultValue)));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl2)) {
                return null;
            }
            return objM4889constructorimpl2;
        }
        Class cls3 = Double.TYPE;
        if (Intrinsics.areEqual(cls3, columnType) || Intrinsics.areEqual(cls3, columnType)) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                objM4889constructorimpl3 = Result.m4889constructorimpl(Double.valueOf(Double.parseDouble(defaultValue)));
            } catch (Throwable th3) {
                Result.Companion companion6 = Result.INSTANCE;
                objM4889constructorimpl3 = Result.m4889constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl3)) {
                return null;
            }
            return objM4889constructorimpl3;
        }
        Class cls4 = Float.TYPE;
        if (Intrinsics.areEqual(cls4, columnType) || Intrinsics.areEqual(cls4, columnType)) {
            try {
                Result.Companion companion7 = Result.INSTANCE;
                objM4889constructorimpl4 = Result.m4889constructorimpl(Float.valueOf(Float.parseFloat(defaultValue)));
            } catch (Throwable th4) {
                Result.Companion companion8 = Result.INSTANCE;
                objM4889constructorimpl4 = Result.m4889constructorimpl(ResultKt.createFailure(th4));
            }
            if (Result.m4895isFailureimpl(objM4889constructorimpl4)) {
                return null;
            }
            return objM4889constructorimpl4;
        }
        Class cls5 = Boolean.TYPE;
        if (!Intrinsics.areEqual(cls5, columnType) && !Intrinsics.areEqual(cls5, columnType)) {
            return defaultValue;
        }
        try {
            Result.Companion companion9 = Result.INSTANCE;
            objM4889constructorimpl5 = Result.m4889constructorimpl(Integer.valueOf(Integer.parseInt(defaultValue)));
        } catch (Throwable th5) {
            Result.Companion companion10 = Result.INSTANCE;
            objM4889constructorimpl5 = Result.m4889constructorimpl(ResultKt.createFailure(th5));
        }
        if (Result.m4895isFailureimpl(objM4889constructorimpl5)) {
            return null;
        }
        return objM4889constructorimpl5;
    }

    public final String i(Class<?> columnType) {
        if (columnType == null) {
            return null;
        }
        Class cls = Integer.TYPE;
        if (!Intrinsics.areEqual(cls, columnType) && !Intrinsics.areEqual(cls, columnType)) {
            Class cls2 = Long.TYPE;
            if (!Intrinsics.areEqual(cls2, columnType) && !Intrinsics.areEqual(cls2, columnType)) {
                Class cls3 = Double.TYPE;
                if (!Intrinsics.areEqual(cls3, columnType) && !Intrinsics.areEqual(cls3, columnType)) {
                    Class cls4 = Float.TYPE;
                    if (!Intrinsics.areEqual(cls4, columnType) && !Intrinsics.areEqual(cls4, columnType)) {
                        if (Intrinsics.areEqual(String.class, columnType)) {
                            return "text";
                        }
                        Class cls5 = Boolean.TYPE;
                        if (Intrinsics.areEqual(cls5, columnType) || Intrinsics.areEqual(cls5, columnType)) {
                            return TypedValues.Custom.S_INT;
                        }
                        if (Intrinsics.areEqual(byte[].class, columnType)) {
                            return "blob";
                        }
                        if (Intrinsics.areEqual(List.class, columnType)) {
                            return "text";
                        }
                        return null;
                    }
                }
                return "real";
            }
        }
        return TypedValues.Custom.S_INT;
    }

    public final String j(Class<?> dbClass) {
        j75 j75Var;
        Map<String, y65> map;
        if (dbClass != null && (j75Var = this.mDbTableMap.get(dbClass)) != null) {
            Intrinsics.checkExpressionValueIsNotNull(j75Var, "mDbTableMap[dbClass] ?: return null");
            String tableName = j75Var.getTableName();
            if (!TextUtils.isEmpty(tableName) && (map = this.mDbColumnMap.get(dbClass)) != null) {
                Intrinsics.checkExpressionValueIsNotNull(map, "mDbColumnMap[dbClass] ?: return null");
                StringBuilder sb = new StringBuilder();
                sb.append("create table ");
                sb.append(tableName);
                sb.append(" ( _id integer primary key autoincrement, ");
                Set<Map.Entry<String, y65>> setEntrySet = map.entrySet();
                int size = setEntrySet.size();
                int i = 0;
                for (Map.Entry<String, y65> entry : setEntrySet) {
                    i++;
                    String key = entry.getKey();
                    y65 value = entry.getValue();
                    if (!TextUtils.isEmpty(key)) {
                        String columnName = value.getColumnName();
                        String strI = i(value.c());
                        Object objH = h(value.c(), value.getDefaultValue());
                        sb.append(columnName);
                        sb.append(" ");
                        sb.append(strI);
                        if (value.getIsUnique()) {
                            sb.append(" not null unique");
                        }
                        if (objH != null) {
                            sb.append(" default ");
                            sb.append(objH);
                        }
                        if (i == size) {
                            sb.append(")");
                        } else {
                            sb.append(Consistents.SPLIT_DOS);
                        }
                    }
                }
                return sb.toString();
            }
        }
        return null;
    }

    public final List<String> k(Class<?> dbClass, int oldVersion) {
        ArrayList arrayList = null;
        if (dbClass == null) {
            return null;
        }
        j75 j75Var = this.mDbTableMap.get(dbClass);
        if (j75Var != null) {
            Intrinsics.checkExpressionValueIsNotNull(j75Var, "mDbTableMap[dbClass] ?: return null");
            String tableName = j75Var.getTableName();
            if (TextUtils.isEmpty(tableName)) {
                return null;
            }
            Map<String, y65> map = this.mDbColumnMap.get(dbClass);
            if (map != null) {
                Intrinsics.checkExpressionValueIsNotNull(map, "mDbColumnMap[dbClass] ?: return null");
                arrayList = new ArrayList();
                for (Map.Entry<String, y65> entry : map.entrySet()) {
                    String key = entry.getKey();
                    y65 value = entry.getValue();
                    if (!TextUtils.isEmpty(key) && value.getAddedVersion() > oldVersion) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("alter table ");
                        sb.append(tableName);
                        sb.append(" add column ");
                        sb.append(value.getColumnName());
                        sb.append(" ");
                        sb.append(i(value.c()));
                        if (value.getIsUnique()) {
                            sb.append(" not null unique");
                        }
                        Object objH = h(value.c(), value.getDefaultValue());
                        if (objH != null) {
                            sb.append(" default ");
                            sb.append(objH);
                        }
                        arrayList.add(sb.toString());
                    }
                }
            }
        }
        return arrayList;
    }

    public final j75 l(Class<?> clazz) {
        try {
            c75 c75Var = (c75) clazz.getAnnotation(c75.class);
            if (c75Var == null) {
                return null;
            }
            Intrinsics.checkExpressionValueIsNotNull(c75Var, "clazz.getAnnotation(DbEn…lass.java) ?: return null");
            j75 j75Var = new j75();
            j75Var.d(c75Var.addedVersion());
            j75Var.f(c75Var.tableName());
            j75Var.e(c75Var.indices());
            return j75Var;
        } catch (Exception e) {
            gjm.b(gjm.b, "DbAnnotationParser", null, e, 2, null);
            return null;
        }
    }

    public final y65 m(Field field) throws SecurityException {
        try {
            field.setAccessible(true);
            d75 d75Var = (d75) field.getAnnotation(d75.class);
            if (d75Var == null) {
                return null;
            }
            y65 y65Var = new y65();
            if (d75Var.dbColumnName().length() == 0) {
                String name = field.getName();
                Intrinsics.checkExpressionValueIsNotNull(name, "field.name");
                y65Var.g(g(name));
            } else {
                y65Var.g(d75Var.dbColumnName());
            }
            y65Var.f(d75Var.addedVersion());
            y65Var.h(field.getType());
            y65Var.j(d75Var.isUnique());
            y65Var.i(d75Var.defaultValue());
            return y65Var;
        } catch (Exception e) {
            gjm.b(gjm.b, "DbAnnotationParser", null, e, 2, null);
            return null;
        }
    }
}
