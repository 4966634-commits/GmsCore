package com.oplus.nearx.track.internal.storage.sp;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.aiunit.vision.upn;
import com.oplus.nearx.track.internal.storage.BaseStorageProvider;
import com.oplus.nearx.track.internal.storage.sp.MultiProcessSharedPreferences;
import com.oplus.nearx.track.internal.utils.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 42\u00020\u0001:\u00021 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006JQ\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\b\u001a\u00020\u00072\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0001\u0012\u00020\n\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\n2\u0010\u0010\r\u001a\f\u0012\u0006\b\u0001\u0012\u00020\n\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u0019\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\n2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ;\u0010\u001b\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\f\u001a\u0004\u0018\u00010\n2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010!J'\u0010%\u001a\u00020$2\u0006\u0010\u001d\u001a\u00020\n2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\"H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010'\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R7\u00103\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00180-j\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0018`.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/sp/MultiProcessSharedPreferencesProvider;", "Lcom/oplus/nearx/track/internal/storage/BaseStorageProvider;", "<init>", "()V", "", "onCreate", "()Z", "Landroid/net/Uri;", "uri", "", "", "projection", "selection", "selectionArgs", "sortOrder", "Landroid/database/Cursor;", "query", "(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;", "getType", "(Landroid/net/Uri;)Ljava/lang/String;", "Landroid/content/ContentValues;", "values", "insert", "(Landroid/net/Uri;Landroid/content/ContentValues;)Landroid/net/Uri;", "", "delete", "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I", "update", "(Landroid/net/Uri;Landroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/String;)I", "name", "mode", "Landroid/content/SharedPreferences;", "b", "(Ljava/lang/String;I)Landroid/content/SharedPreferences;", "Ljava/util/ArrayList;", "keysModified", "", "d", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "c", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/UriMatcher;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/content/UriMatcher;", "mUriMatcher", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "j", "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()Ljava/util/HashMap;", "mListenersCount", "n", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class MultiProcessSharedPreferencesProvider extends BaseStorageProvider {

    @Nullable
    public static String l;

    @Nullable
    public static Uri m;

    /* renamed from: i, reason: from kotlin metadata */
    public UriMatcher mUriMatcher = new UriMatcher(-1);

    /* renamed from: j, reason: from kotlin metadata */
    public final Lazy mListenersCount = LazyKt.lazy(new Function0<HashMap<String, Integer>>() { // from class: com.oplus.nearx.track.internal.storage.sp.MultiProcessSharedPreferencesProvider$mListenersCount$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final HashMap<String, Integer> invoke() {
            return new HashMap<>();
        }
    });
    public static final /* synthetic */ KProperty[] k = {Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(MultiProcessSharedPreferencesProvider.class), "mListenersCount", "getMListenersCount()Ljava/util/HashMap;"))};

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/oplus/nearx/track/internal/storage/sp/MultiProcessSharedPreferencesProvider$a;", "Landroid/database/MatrixCursor;", "Landroid/os/Bundle;", "extras", "<init>", "(Landroid/os/Bundle;)V", "getExtras", "()Landroid/os/Bundle;", "respond", "(Landroid/os/Bundle;)Landroid/os/Bundle;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/os/Bundle;", "mBundle", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
    public static final class a extends MatrixCursor {

        /* renamed from: i, reason: from kotlin metadata */
        public Bundle mBundle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Bundle extras) {
            super(new String[0], 0);
            Intrinsics.checkParameterIsNotNull(extras, "extras");
            this.mBundle = extras;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        @NotNull
        public Bundle getExtras() {
            return this.mBundle;
        }

        @Override // android.database.AbstractCursor, android.database.Cursor
        @NotNull
        public Bundle respond(@NotNull Bundle extras) {
            Intrinsics.checkParameterIsNotNull(extras, "extras");
            this.mBundle = extras;
            return extras;
        }
    }

    public final HashMap<String, Integer> a() {
        Lazy lazy = this.mListenersCount;
        KProperty kProperty = k[0];
        return (HashMap) lazy.getValue();
    }

    public final SharedPreferences b(String name, int mode) {
        Context context = getContext();
        if (context == null) {
            Intrinsics.throwNpe();
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(name, mode);
        Intrinsics.checkExpressionValueIsNotNull(sharedPreferences, "context!!.getSharedPreferences(name, mode)");
        return sharedPreferences;
    }

    public final String c(String name) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%1$s_%2$s", Arrays.copyOf(new Object[]{MultiProcessSharedPreferences.class.getName(), name}, 2));
        Intrinsics.checkExpressionValueIsNotNull(str, "java.lang.String.format(format, *args)");
        return str;
    }

    public final void d(String name, ArrayList<String> keysModified) {
        Context it;
        if (keysModified == null || keysModified.isEmpty() || (it = getContext()) == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction(c(name));
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        intent.setPackage(it.getPackageName());
        intent.putExtra("name", name);
        intent.putExtra("value", keysModified);
        it.sendBroadcast(intent);
    }

    @Override // android.content.ContentProvider
    public int delete(@NotNull Uri uri, @Nullable String selection, @Nullable String[] selectionArgs) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        throw new UnsupportedOperationException("No external delete");
    }

    @Override // android.content.ContentProvider
    @Nullable
    public String getType(@NotNull Uri uri) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        throw new UnsupportedOperationException("No external call");
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Uri insert(@NotNull Uri uri, @Nullable ContentValues values) {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        throw new UnsupportedOperationException("No external insert");
    }

    @Override // com.oplus.nearx.track.internal.storage.BaseStorageProvider, android.content.ContentProvider
    public boolean onCreate() {
        super.onCreate();
        StringBuilder sb = new StringBuilder();
        Context context = getContext();
        sb.append(context != null ? context.getPackageName() : null);
        sb.append(".Track.MultiProcessSharedPreferencesProvider");
        l = sb.toString();
        m = Uri.parse("content://" + l);
        Logger.b(upn.b(), "MultiProcessSharedPreferencesProvider", "AUTHORITY:" + l, null, null, 12, null);
        Logger.b(upn.b(), "MultiProcessSharedPreferencesProvider", "AUTHORITY_URI:" + String.valueOf(m), null, null, 12, null);
        UriMatcher uriMatcher = new UriMatcher(-1);
        this.mUriMatcher = uriMatcher;
        uriMatcher.addURI(l, "*/getAll", 1);
        this.mUriMatcher.addURI(l, "*/getString", 2);
        this.mUriMatcher.addURI(l, "*/getInt", 3);
        this.mUriMatcher.addURI(l, "*/getLong", 4);
        this.mUriMatcher.addURI(l, "*/getFloat", 5);
        this.mUriMatcher.addURI(l, "*/getBoolean", 6);
        this.mUriMatcher.addURI(l, "*/contains", 7);
        this.mUriMatcher.addURI(l, "*/apply", 8);
        this.mUriMatcher.addURI(l, "*/commit", 9);
        this.mUriMatcher.addURI(l, "*/registerOnSharedPreferenceChangeListener", 10);
        this.mUriMatcher.addURI(l, "*/unregisterOnSharedPreferenceChangeListener", 11);
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NotNull Uri uri, @Nullable String[] projection, @Nullable String selection, @Nullable String[] selectionArgs, @Nullable String sortOrder) throws NumberFormatException {
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        String name = uri.getPathSegments().get(0);
        if (selectionArgs == null) {
            Intrinsics.throwNpe();
        }
        int i = Integer.parseInt(selectionArgs[0]);
        String str = selectionArgs[1];
        String str2 = selectionArgs[2];
        Bundle bundle = new Bundle();
        switch (this.mUriMatcher.match(uri)) {
            case 1:
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                Map<String, ?> all = b(name, i).getAll();
                if (all == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.HashMap<kotlin.String?, *> /* = java.util.HashMap<kotlin.String?, *> */");
                }
                bundle.putSerializable("value", (HashMap) all);
                break;
            case 2:
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                bundle.putString("value", b(name, i).getString(str, str2));
                break;
            case 3:
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                bundle.putInt("value", b(name, i).getInt(str, Integer.parseInt(str2)));
                break;
            case 4:
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                bundle.putLong("value", b(name, i).getLong(str, Long.parseLong(str2)));
                break;
            case 5:
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                bundle.putFloat("value", b(name, i).getFloat(str, Float.parseFloat(str2)));
                break;
            case 6:
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                bundle.putBoolean("value", b(name, i).getBoolean(str, Boolean.parseBoolean(str2)));
                break;
            case 7:
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                bundle.putBoolean("value", b(name, i).contains(str));
                break;
            case 8:
            case 9:
            default:
                Logger.b(upn.b(), "MultiProcessSharedPreferencesProvider", "At query, This is Unknown Uri：" + uri + ", AUTHORITY = " + l, null, null, 12, null);
                break;
            case 10:
                Integer num = a().get(name);
                int iIntValue = (num != null ? num.intValue() : 0) + 1;
                HashMap<String, Integer> mapA = a();
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                mapA.put(name, Integer.valueOf(iIntValue));
                Integer num2 = a().get(name);
                bundle.putBoolean("value", iIntValue == (num2 != null ? num2 : 0).intValue());
                break;
            case 11:
                Integer num3 = a().get(name);
                int iIntValue2 = (num3 != null ? num3.intValue() : 0) - 1;
                if (iIntValue2 > 0) {
                    HashMap<String, Integer> mapA2 = a();
                    Intrinsics.checkExpressionValueIsNotNull(name, "name");
                    mapA2.put(name, Integer.valueOf(iIntValue2));
                    Integer num4 = a().get(name);
                    bundle.putBoolean("value", iIntValue2 == (num4 != null ? num4 : 0).intValue());
                    break;
                } else {
                    a().remove(name);
                    bundle.putBoolean("value", !a().containsKey(name));
                    break;
                }
        }
        return new a(bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    @Override // android.content.ContentProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int update(@NotNull Uri uri, @Nullable ContentValues values, @Nullable String selection, @Nullable String[] selectionArgs) throws NumberFormatException {
        boolean z;
        ArrayList<String> arrayList;
        Intrinsics.checkParameterIsNotNull(uri, "uri");
        int i = 0;
        String name = uri.getPathSegments().get(0);
        if (selectionArgs == null) {
            Intrinsics.throwNpe();
        }
        int i2 = Integer.parseInt(selectionArgs[0]);
        Intrinsics.checkExpressionValueIsNotNull(name, "name");
        SharedPreferences sharedPreferencesB = b(name, i2);
        int iMatch = this.mUriMatcher.match(uri);
        if (iMatch != 8 && iMatch != 9) {
            Logger.b(upn.b(), "MultiProcessSharedPreferencesProvider", "At update, This is Unknown Uri：" + uri + ", AUTHORITY = " + l, null, null, 12, null);
            return 0;
        }
        if (a().get(name) == null) {
            z = false;
        } else {
            Integer num = a().get(name);
            if (num == null) {
                Intrinsics.throwNpe();
            }
            if (Intrinsics.compare(num.intValue(), 0) > 0) {
                z = true;
            }
        }
        Map<String, ?> mapEmptyMap = MapsKt.emptyMap();
        if (z) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            Map<String, ?> all = sharedPreferencesB.getAll();
            Intrinsics.checkExpressionValueIsNotNull(all, "preferences.all");
            arrayList = arrayList2;
            mapEmptyMap = all;
        } else {
            arrayList = null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesB.edit();
        Intrinsics.checkExpressionValueIsNotNull(editorEdit, "preferences.edit()");
        if (Boolean.parseBoolean(selectionArgs[1])) {
            if (z && !mapEmptyMap.isEmpty()) {
                Iterator<Map.Entry<String, ?>> it = mapEmptyMap.entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    if (arrayList != null) {
                        arrayList.add(key);
                    }
                }
            }
            editorEdit.clear();
        }
        if (values != null) {
            for (Map.Entry<String, Object> entry : values.valueSet()) {
                String key2 = entry.getKey();
                Object value = entry.getValue();
                if ((value instanceof MultiProcessSharedPreferences.b) || value == null) {
                    editorEdit.remove(key2);
                    if (z && mapEmptyMap.containsKey(key2) && arrayList != null) {
                        arrayList.add(key2);
                    }
                } else if (z && ((!mapEmptyMap.containsKey(key2) || (mapEmptyMap.containsKey(key2) && !Intrinsics.areEqual(value, mapEmptyMap.get(key2)))) && arrayList != null)) {
                    arrayList.add(key2);
                }
                if (value instanceof String) {
                    if (value == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                    }
                    editorEdit.putString(key2, (String) value);
                } else if (value instanceof Integer) {
                    if (value == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                    }
                    editorEdit.putInt(key2, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    if (value == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
                    }
                    editorEdit.putLong(key2, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    if (value == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
                    }
                    editorEdit.putFloat(key2, ((Float) value).floatValue());
                } else if (!(value instanceof Boolean)) {
                    continue;
                } else {
                    if (value == null) {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                    editorEdit.putBoolean(key2, ((Boolean) value).booleanValue());
                }
            }
        }
        if (z && arrayList != null && arrayList.isEmpty()) {
            i = 1;
        } else {
            if (iMatch == 8) {
                editorEdit.apply();
                d(name, arrayList);
            } else if (iMatch == 9 && editorEdit.commit()) {
                d(name, arrayList);
            }
            i = 1;
        }
        if (values != null) {
            values.clear();
        }
        return i;
    }
}
