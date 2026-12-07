package com.heytap.health.core.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hnh;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes10.dex */
public abstract class SPContentAdapter<T> extends ContentAdapter {
    protected final String TAG;
    private Gson mGson;

    public SPContentAdapter(ContentProvider contentProvider) {
        super(contentProvider);
        this.TAG = getClass().getSimpleName();
        this.mGson = new Gson();
    }

    private Object getFieldValue(Field field, Object obj) {
        if (field != null && obj != null) {
            Class<?> type = field.getType();
            try {
                if (type == Long.TYPE) {
                    return Long.valueOf(field.getLong(obj));
                }
                if (type == Integer.TYPE) {
                    return Integer.valueOf(field.getInt(obj));
                }
                if (type == Double.TYPE) {
                    return Double.valueOf(field.getDouble(obj));
                }
                if (type == Boolean.TYPE) {
                    return Boolean.valueOf(field.getBoolean(obj));
                }
                if (type == String.class) {
                    return field.get(obj);
                }
                return null;
            } catch (IllegalAccessException e) {
                f2b.g(this.TAG, e.getMessage());
            }
        }
        return null;
    }

    public Cursor buildCursor(String[] strArr, T t) throws NoSuchFieldException, SecurityException {
        Field field;
        f2b.c(this.TAG, "buildCursor");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        if (strArr == null) {
            Field[] fields = t.getClass().getFields();
            while (i < fields.length) {
                arrayList2.add(fields[i].getName());
                arrayList.add(getFieldValue(fields[i], t));
                i++;
            }
        } else {
            while (i < strArr.length) {
                String str = strArr[i];
                arrayList2.add(str);
                try {
                    field = t.getClass().getField(str);
                } catch (NoSuchFieldException e) {
                    f2b.g(this.TAG, e.getMessage());
                    field = null;
                }
                arrayList.add(getFieldValue(field, t));
                i++;
            }
        }
        if (arrayList.size() == 0) {
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor((String[]) arrayList2.toArray(new String[arrayList2.size()]), 1);
        matrixCursor.addRow(arrayList);
        return matrixCursor;
    }

    public T deSerialize(String str, String str2, Class<T> cls) {
        f2b.c(this.TAG, "deSerialize");
        String strT = hnh.m(str).t(str2);
        T t = null;
        if (!TextUtils.isEmpty(strT)) {
            try {
                t = (T) this.mGson.fromJson(strT, (Class) cls);
                f2b.c(this.TAG, "deSerialize---jsonT: " + strT);
                return t;
            } catch (Exception e) {
                f2b.g(this.TAG, e.getMessage());
                hnh.m(str).H(str2);
            }
        }
        return t;
    }

    public void serialize(T t, String str, String str2) {
        String json = this.mGson.toJson(t);
        f2b.c(this.TAG, "serialize---jsonT: " + json);
        if (TextUtils.isEmpty(json)) {
            return;
        }
        hnh.m(str).B(str2, json);
    }

    public void setContentValues(T t, ContentValues contentValues) throws IllegalAccessException, NoSuchFieldException, IllegalArgumentException {
        Iterator<String> it = contentValues.keySet().iterator();
        while (it.hasNext()) {
            try {
                Field field = t.getClass().getField(it.next());
                Class<?> type = field.getType();
                String name = field.getName();
                if (type == Long.TYPE) {
                    Long asLong = contentValues.getAsLong(name);
                    if (asLong != null) {
                        field.setLong(t, asLong.longValue());
                    }
                } else if (type == Integer.TYPE) {
                    Integer asInteger = contentValues.getAsInteger(name);
                    if (asInteger != null) {
                        field.setInt(t, asInteger.intValue());
                    }
                } else if (type == Double.TYPE) {
                    Double asDouble = contentValues.getAsDouble(name);
                    if (asDouble != null) {
                        field.setDouble(t, asDouble.doubleValue());
                    }
                } else if (type == Boolean.TYPE) {
                    Boolean asBoolean = contentValues.getAsBoolean(name);
                    if (asBoolean != null) {
                        field.setBoolean(t, asBoolean.booleanValue());
                    }
                } else if (type == String.class) {
                    field.set(t, Objects.toString(contentValues.getAsString(name), ""));
                }
            } catch (Exception e) {
                f2b.g(this.TAG, e.getMessage());
            }
        }
    }
}
