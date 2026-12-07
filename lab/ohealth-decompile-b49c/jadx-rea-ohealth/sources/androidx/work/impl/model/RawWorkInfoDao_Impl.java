package androidx.work.impl.model;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.RelationUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.NetworkType;
import androidx.work.WorkInfo;
import androidx.work.impl.model.RawWorkInfoDao_Impl;
import androidx.work.impl.model.WorkSpec;
import androidx.work.impl.utils.NetworkRequestCompat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* loaded from: classes9.dex */
public final class RawWorkInfoDao_Impl implements RawWorkInfoDao {
    private final RoomDatabase __db;

    public RawWorkInfoDao_Impl(@NonNull RoomDatabase roomDatabase) {
        this.__db = roomDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkProgressAsandroidxWorkData(@NonNull HashMap<String, ArrayList<Data>> map) {
        Set<String> setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            RelationUtil.recursiveFetchHashMap(map, true, new Function1() { // from class: com.oplus.aiunit.vision.rlf
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RawWorkInfoDao_Impl.a(this.i, (HashMap) obj);
                }
            });
            return;
        }
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        Iterator<String> it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            roomSQLiteQueryAcquire.bindString(i, it.next());
            i++;
        }
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "work_spec_id");
            if (columnIndex == -1) {
                return;
            }
            while (cursorQuery.moveToNext()) {
                ArrayList<Data> arrayList = map.get(cursorQuery.getString(columnIndex));
                if (arrayList != null) {
                    arrayList.add(Data.fromByteArray(cursorQuery.getBlob(0)));
                }
            }
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void __fetchRelationshipWorkTagAsjavaLangString(@NonNull HashMap<String, ArrayList<String>> map) {
        Set<String> setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            RelationUtil.recursiveFetchHashMap(map, true, new Function1() { // from class: com.oplus.aiunit.vision.qlf
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RawWorkInfoDao_Impl.b(this.i, (HashMap) obj);
                }
            });
            return;
        }
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size);
        Iterator<String> it = setKeySet.iterator();
        int i = 1;
        while (it.hasNext()) {
            roomSQLiteQueryAcquire.bindString(i, it.next());
            i++;
        }
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "work_spec_id");
            if (columnIndex == -1) {
                return;
            }
            while (cursorQuery.moveToNext()) {
                ArrayList<String> arrayList = map.get(cursorQuery.getString(columnIndex));
                if (arrayList != null) {
                    arrayList.add(cursorQuery.getString(0));
                }
            }
        } finally {
            cursorQuery.close();
        }
    }

    public static /* synthetic */ Unit a(RawWorkInfoDao_Impl rawWorkInfoDao_Impl, HashMap map) {
        rawWorkInfoDao_Impl.__fetchRelationshipWorkProgressAsandroidxWorkData(map);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit b(RawWorkInfoDao_Impl rawWorkInfoDao_Impl, HashMap map) {
        rawWorkInfoDao_Impl.__fetchRelationshipWorkTagAsjavaLangString(map);
        return Unit.INSTANCE;
    }

    @NonNull
    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public List<WorkSpec.WorkInfoPojo> getWorkInfoPojos(SupportSQLiteQuery supportSQLiteQuery) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i7;
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, supportSQLiteQuery, true, null);
        try {
            int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "id");
            int columnIndex2 = CursorUtil.getColumnIndex(cursorQuery, "state");
            int columnIndex3 = CursorUtil.getColumnIndex(cursorQuery, "output");
            int columnIndex4 = CursorUtil.getColumnIndex(cursorQuery, "initial_delay");
            int columnIndex5 = CursorUtil.getColumnIndex(cursorQuery, "interval_duration");
            int columnIndex6 = CursorUtil.getColumnIndex(cursorQuery, "flex_duration");
            int columnIndex7 = CursorUtil.getColumnIndex(cursorQuery, "run_attempt_count");
            int columnIndex8 = CursorUtil.getColumnIndex(cursorQuery, "backoff_policy");
            int columnIndex9 = CursorUtil.getColumnIndex(cursorQuery, "backoff_delay_duration");
            int columnIndex10 = CursorUtil.getColumnIndex(cursorQuery, "last_enqueue_time");
            int columnIndex11 = CursorUtil.getColumnIndex(cursorQuery, "period_count");
            int columnIndex12 = CursorUtil.getColumnIndex(cursorQuery, "generation");
            int columnIndex13 = CursorUtil.getColumnIndex(cursorQuery, "next_schedule_time_override");
            int columnIndex14 = CursorUtil.getColumnIndex(cursorQuery, DownloadService.KEY_STOP_REASON);
            int columnIndex15 = CursorUtil.getColumnIndex(cursorQuery, "required_network_type");
            int columnIndex16 = CursorUtil.getColumnIndex(cursorQuery, "required_network_request");
            int columnIndex17 = CursorUtil.getColumnIndex(cursorQuery, "requires_charging");
            int columnIndex18 = CursorUtil.getColumnIndex(cursorQuery, "requires_device_idle");
            int columnIndex19 = CursorUtil.getColumnIndex(cursorQuery, "requires_battery_not_low");
            int columnIndex20 = CursorUtil.getColumnIndex(cursorQuery, "requires_storage_not_low");
            int columnIndex21 = CursorUtil.getColumnIndex(cursorQuery, "trigger_content_update_delay");
            int columnIndex22 = CursorUtil.getColumnIndex(cursorQuery, "trigger_max_content_delay");
            int columnIndex23 = CursorUtil.getColumnIndex(cursorQuery, "content_uri_triggers");
            HashMap<String, ArrayList<String>> map = new HashMap<>();
            int i8 = columnIndex13;
            HashMap<String, ArrayList<Data>> map2 = new HashMap<>();
            while (cursorQuery.moveToNext()) {
                int i9 = columnIndex12;
                String string = cursorQuery.getString(columnIndex);
                if (map.containsKey(string)) {
                    i7 = columnIndex11;
                } else {
                    i7 = columnIndex11;
                    map.put(string, new ArrayList<>());
                }
                String string2 = cursorQuery.getString(columnIndex);
                if (!map2.containsKey(string2)) {
                    map2.put(string2, new ArrayList<>());
                }
                columnIndex12 = i9;
                columnIndex11 = i7;
            }
            int i10 = columnIndex11;
            int i11 = columnIndex12;
            int i12 = -1;
            cursorQuery.moveToPosition(-1);
            __fetchRelationshipWorkTagAsjavaLangString(map);
            __fetchRelationshipWorkProgressAsandroidxWorkData(map2);
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                String string3 = columnIndex == i12 ? null : cursorQuery.getString(columnIndex);
                WorkInfo.State stateIntToState = columnIndex2 == i12 ? null : WorkTypeConverters.intToState(cursorQuery.getInt(columnIndex2));
                Data dataFromByteArray = columnIndex3 == i12 ? null : Data.fromByteArray(cursorQuery.getBlob(columnIndex3));
                long j = columnIndex4 == i12 ? 0L : cursorQuery.getLong(columnIndex4);
                long j2 = columnIndex5 == i12 ? 0L : cursorQuery.getLong(columnIndex5);
                long j3 = columnIndex6 == i12 ? 0L : cursorQuery.getLong(columnIndex6);
                int i13 = columnIndex7 == i12 ? 0 : cursorQuery.getInt(columnIndex7);
                BackoffPolicy backoffPolicyIntToBackoffPolicy = columnIndex8 == i12 ? null : WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(columnIndex8));
                long j4 = columnIndex9 == i12 ? 0L : cursorQuery.getLong(columnIndex9);
                long j5 = columnIndex10 == i12 ? 0L : cursorQuery.getLong(columnIndex10);
                int i14 = i10;
                if (i14 == i12) {
                    int i15 = i11;
                    i = columnIndex2;
                    i2 = i15;
                    i3 = 0;
                } else {
                    int i16 = i11;
                    i = columnIndex2;
                    i2 = i16;
                    i3 = cursorQuery.getInt(i14);
                }
                if (i2 == i12) {
                    int i17 = i8;
                    i4 = i2;
                    i5 = i17;
                    i6 = 0;
                } else {
                    int i18 = cursorQuery.getInt(i2);
                    int i19 = i8;
                    i4 = i2;
                    i5 = i19;
                    i6 = i18;
                }
                long j6 = i5 == i12 ? 0L : cursorQuery.getLong(i5);
                int i20 = i5;
                int i21 = columnIndex14;
                int i22 = i21 == i12 ? 0 : cursorQuery.getInt(i21);
                columnIndex14 = i21;
                int i23 = columnIndex15;
                NetworkType networkTypeIntToNetworkType = i23 == i12 ? null : WorkTypeConverters.intToNetworkType(cursorQuery.getInt(i23));
                columnIndex15 = i23;
                int i24 = columnIndex16;
                NetworkRequestCompat networkRequest$work_runtime_release = i24 == i12 ? null : WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorQuery.getBlob(i24));
                columnIndex16 = i24;
                int i25 = columnIndex17;
                if (i25 == i12) {
                    z = false;
                } else {
                    z = cursorQuery.getInt(i25) != 0;
                }
                columnIndex17 = i25;
                int i26 = columnIndex18;
                if (i26 == i12) {
                    z2 = false;
                } else {
                    z2 = cursorQuery.getInt(i26) != 0;
                }
                columnIndex18 = i26;
                int i27 = columnIndex19;
                if (i27 == i12) {
                    z3 = false;
                } else {
                    z3 = cursorQuery.getInt(i27) != 0;
                }
                columnIndex19 = i27;
                int i28 = columnIndex20;
                if (i28 == i12) {
                    z4 = false;
                } else {
                    z4 = cursorQuery.getInt(i28) != 0;
                }
                columnIndex20 = i28;
                int i29 = columnIndex21;
                long j7 = i29 == i12 ? 0L : cursorQuery.getLong(i29);
                columnIndex21 = i29;
                int i30 = columnIndex22;
                long j8 = i30 != i12 ? cursorQuery.getLong(i30) : 0L;
                columnIndex22 = i30;
                int i31 = columnIndex23;
                HashMap<String, ArrayList<String>> map3 = map;
                arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j, j2, j3, new Constraints(networkRequest$work_runtime_release, networkTypeIntToNetworkType, z, z2, z3, z4, j7, j8, i31 == i12 ? null : WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.getBlob(i31))), i13, backoffPolicyIntToBackoffPolicy, j4, j5, i3, i6, j6, i22, map.get(cursorQuery.getString(columnIndex)), map2.get(cursorQuery.getString(columnIndex))));
                columnIndex23 = i31;
                columnIndex2 = i;
                map = map3;
                i12 = -1;
                i11 = i4;
                i8 = i20;
                i10 = i14;
            }
            cursorQuery.close();
            return arrayList;
        } catch (Throwable th) {
            cursorQuery.close();
            throw th;
        }
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public Flow<List<WorkSpec.WorkInfoPojo>> getWorkInfoPojosFlow(final SupportSQLiteQuery supportSQLiteQuery) {
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.RawWorkInfoDao_Impl.2
            @Override // java.util.concurrent.Callable
            @NonNull
            public List<WorkSpec.WorkInfoPojo> call() throws Exception {
                int i;
                int i2;
                int i3;
                int i4;
                int i5;
                int i6;
                long j;
                int i7;
                int i8;
                int i9;
                int i10;
                int i11;
                int i12;
                int i13;
                NetworkType networkType;
                int i14;
                int i15;
                NetworkRequestCompat networkRequestCompat;
                int i16;
                int i17;
                boolean z;
                int i18;
                int i19;
                boolean z2;
                int i20;
                int i21;
                boolean z3;
                int i22;
                int i23;
                boolean z4;
                long j2;
                int i24;
                int i25;
                int i26;
                Cursor cursorQuery = DBUtil.query(RawWorkInfoDao_Impl.this.__db, supportSQLiteQuery, true, null);
                try {
                    int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "id");
                    int columnIndex2 = CursorUtil.getColumnIndex(cursorQuery, "state");
                    int columnIndex3 = CursorUtil.getColumnIndex(cursorQuery, "output");
                    int columnIndex4 = CursorUtil.getColumnIndex(cursorQuery, "initial_delay");
                    int columnIndex5 = CursorUtil.getColumnIndex(cursorQuery, "interval_duration");
                    int columnIndex6 = CursorUtil.getColumnIndex(cursorQuery, "flex_duration");
                    int columnIndex7 = CursorUtil.getColumnIndex(cursorQuery, "run_attempt_count");
                    int columnIndex8 = CursorUtil.getColumnIndex(cursorQuery, "backoff_policy");
                    int columnIndex9 = CursorUtil.getColumnIndex(cursorQuery, "backoff_delay_duration");
                    int columnIndex10 = CursorUtil.getColumnIndex(cursorQuery, "last_enqueue_time");
                    int columnIndex11 = CursorUtil.getColumnIndex(cursorQuery, "period_count");
                    int columnIndex12 = CursorUtil.getColumnIndex(cursorQuery, "generation");
                    int columnIndex13 = CursorUtil.getColumnIndex(cursorQuery, "next_schedule_time_override");
                    int columnIndex14 = CursorUtil.getColumnIndex(cursorQuery, DownloadService.KEY_STOP_REASON);
                    int columnIndex15 = CursorUtil.getColumnIndex(cursorQuery, "required_network_type");
                    int columnIndex16 = CursorUtil.getColumnIndex(cursorQuery, "required_network_request");
                    int columnIndex17 = CursorUtil.getColumnIndex(cursorQuery, "requires_charging");
                    int columnIndex18 = CursorUtil.getColumnIndex(cursorQuery, "requires_device_idle");
                    int columnIndex19 = CursorUtil.getColumnIndex(cursorQuery, "requires_battery_not_low");
                    int columnIndex20 = CursorUtil.getColumnIndex(cursorQuery, "requires_storage_not_low");
                    int columnIndex21 = CursorUtil.getColumnIndex(cursorQuery, "trigger_content_update_delay");
                    int columnIndex22 = CursorUtil.getColumnIndex(cursorQuery, "trigger_max_content_delay");
                    int columnIndex23 = CursorUtil.getColumnIndex(cursorQuery, "content_uri_triggers");
                    HashMap map = new HashMap();
                    int i27 = columnIndex13;
                    HashMap map2 = new HashMap();
                    while (cursorQuery.moveToNext()) {
                        int i28 = columnIndex12;
                        String string = cursorQuery.getString(columnIndex);
                        if (map.containsKey(string)) {
                            i26 = columnIndex11;
                        } else {
                            i26 = columnIndex11;
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorQuery.getString(columnIndex);
                        if (!map2.containsKey(string2)) {
                            map2.put(string2, new ArrayList());
                        }
                        columnIndex12 = i28;
                        columnIndex11 = i26;
                    }
                    int i29 = columnIndex11;
                    int i30 = columnIndex12;
                    int i31 = -1;
                    cursorQuery.moveToPosition(-1);
                    RawWorkInfoDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(map);
                    RawWorkInfoDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string3 = columnIndex == i31 ? null : cursorQuery.getString(columnIndex);
                        WorkInfo.State stateIntToState = columnIndex2 == i31 ? null : WorkTypeConverters.intToState(cursorQuery.getInt(columnIndex2));
                        Data dataFromByteArray = columnIndex3 == i31 ? null : Data.fromByteArray(cursorQuery.getBlob(columnIndex3));
                        long j3 = columnIndex4 == i31 ? 0L : cursorQuery.getLong(columnIndex4);
                        long j4 = columnIndex5 == i31 ? 0L : cursorQuery.getLong(columnIndex5);
                        long j5 = columnIndex6 == i31 ? 0L : cursorQuery.getLong(columnIndex6);
                        int i32 = columnIndex7 == i31 ? 0 : cursorQuery.getInt(columnIndex7);
                        BackoffPolicy backoffPolicyIntToBackoffPolicy = columnIndex8 == i31 ? null : WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(columnIndex8));
                        long j6 = columnIndex9 == i31 ? 0L : cursorQuery.getLong(columnIndex9);
                        long j7 = columnIndex10 == i31 ? 0L : cursorQuery.getLong(columnIndex10);
                        int i33 = i29;
                        if (i33 == i31) {
                            int i34 = i30;
                            i = columnIndex2;
                            i2 = i34;
                            i3 = 0;
                        } else {
                            int i35 = i30;
                            i = columnIndex2;
                            i2 = i35;
                            i3 = cursorQuery.getInt(i33);
                        }
                        if (i2 == i31) {
                            int i36 = i27;
                            i4 = i2;
                            i5 = i36;
                            i6 = 0;
                        } else {
                            int i37 = cursorQuery.getInt(i2);
                            int i38 = i27;
                            i4 = i2;
                            i5 = i38;
                            i6 = i37;
                        }
                        if (i5 == i31) {
                            int i39 = columnIndex14;
                            i7 = i5;
                            i8 = i39;
                            j = 0;
                        } else {
                            j = cursorQuery.getLong(i5);
                            int i40 = columnIndex14;
                            i7 = i5;
                            i8 = i40;
                        }
                        if (i8 == i31) {
                            int i41 = columnIndex15;
                            i9 = i8;
                            i10 = i41;
                            i11 = 0;
                        } else {
                            int i42 = cursorQuery.getInt(i8);
                            int i43 = columnIndex15;
                            i9 = i8;
                            i10 = i43;
                            i11 = i42;
                        }
                        if (i10 == i31) {
                            int i44 = columnIndex16;
                            i12 = i10;
                            i13 = i44;
                            networkType = null;
                        } else {
                            NetworkType networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorQuery.getInt(i10));
                            int i45 = columnIndex16;
                            i12 = i10;
                            i13 = i45;
                            networkType = networkTypeIntToNetworkType;
                        }
                        if (i13 == i31) {
                            int i46 = columnIndex17;
                            i14 = i13;
                            i15 = i46;
                            networkRequestCompat = null;
                        } else {
                            NetworkRequestCompat networkRequest$work_runtime_release = WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorQuery.getBlob(i13));
                            int i47 = columnIndex17;
                            i14 = i13;
                            i15 = i47;
                            networkRequestCompat = networkRequest$work_runtime_release;
                        }
                        if (i15 == i31) {
                            int i48 = columnIndex18;
                            i16 = i15;
                            i17 = i48;
                            z = false;
                        } else {
                            boolean z5 = cursorQuery.getInt(i15) != 0;
                            int i49 = columnIndex18;
                            i16 = i15;
                            i17 = i49;
                            z = z5;
                        }
                        if (i17 == i31) {
                            int i50 = columnIndex19;
                            i18 = i17;
                            i19 = i50;
                            z2 = false;
                        } else {
                            boolean z6 = cursorQuery.getInt(i17) != 0;
                            int i51 = columnIndex19;
                            i18 = i17;
                            i19 = i51;
                            z2 = z6;
                        }
                        if (i19 == i31) {
                            int i52 = columnIndex20;
                            i20 = i19;
                            i21 = i52;
                            z3 = false;
                        } else {
                            boolean z7 = cursorQuery.getInt(i19) != 0;
                            int i53 = columnIndex20;
                            i20 = i19;
                            i21 = i53;
                            z3 = z7;
                        }
                        if (i21 == i31) {
                            int i54 = columnIndex21;
                            i22 = i21;
                            i23 = i54;
                            z4 = false;
                        } else {
                            boolean z8 = cursorQuery.getInt(i21) != 0;
                            int i55 = columnIndex21;
                            i22 = i21;
                            i23 = i55;
                            z4 = z8;
                        }
                        if (i23 == i31) {
                            int i56 = columnIndex22;
                            i24 = i23;
                            i25 = i56;
                            j2 = 0;
                        } else {
                            j2 = cursorQuery.getLong(i23);
                            int i57 = columnIndex22;
                            i24 = i23;
                            i25 = i57;
                        }
                        int i58 = columnIndex23;
                        int i59 = i25;
                        HashMap map3 = map;
                        arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j3, j4, j5, new Constraints(networkRequestCompat, networkType, z, z2, z3, z4, j2, i25 != i31 ? cursorQuery.getLong(i25) : 0L, i58 == i31 ? null : WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.getBlob(i58))), i32, backoffPolicyIntToBackoffPolicy, j6, j7, i3, i6, j, i11, (ArrayList) map.get(cursorQuery.getString(columnIndex)), (ArrayList) map2.get(cursorQuery.getString(columnIndex))));
                        columnIndex23 = i58;
                        columnIndex2 = i;
                        i30 = i4;
                        i27 = i7;
                        columnIndex14 = i9;
                        columnIndex15 = i12;
                        columnIndex16 = i14;
                        columnIndex17 = i16;
                        columnIndex18 = i18;
                        columnIndex19 = i20;
                        columnIndex20 = i22;
                        columnIndex21 = i24;
                        columnIndex22 = i59;
                        i29 = i33;
                        map = map3;
                        i31 = -1;
                    }
                    cursorQuery.close();
                    return arrayList;
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
        });
    }

    @Override // androidx.work.impl.model.RawWorkInfoDao
    public LiveData<List<WorkSpec.WorkInfoPojo>> getWorkInfoPojosLiveData(final SupportSQLiteQuery supportSQLiteQuery) {
        return this.__db.getInvalidationTracker().createLiveData(new String[]{"WorkTag", "WorkProgress", "WorkSpec"}, false, (Callable) new Callable<List<WorkSpec.WorkInfoPojo>>() { // from class: androidx.work.impl.model.RawWorkInfoDao_Impl.1
            @Override // java.util.concurrent.Callable
            @Nullable
            public List<WorkSpec.WorkInfoPojo> call() throws Exception {
                int i;
                int i2;
                int i3;
                int i4;
                int i5;
                int i6;
                long j;
                int i7;
                int i8;
                int i9;
                int i10;
                int i11;
                int i12;
                int i13;
                NetworkType networkType;
                int i14;
                int i15;
                NetworkRequestCompat networkRequestCompat;
                int i16;
                int i17;
                boolean z;
                int i18;
                int i19;
                boolean z2;
                int i20;
                int i21;
                boolean z3;
                int i22;
                int i23;
                boolean z4;
                long j2;
                int i24;
                int i25;
                int i26;
                Cursor cursorQuery = DBUtil.query(RawWorkInfoDao_Impl.this.__db, supportSQLiteQuery, true, null);
                try {
                    int columnIndex = CursorUtil.getColumnIndex(cursorQuery, "id");
                    int columnIndex2 = CursorUtil.getColumnIndex(cursorQuery, "state");
                    int columnIndex3 = CursorUtil.getColumnIndex(cursorQuery, "output");
                    int columnIndex4 = CursorUtil.getColumnIndex(cursorQuery, "initial_delay");
                    int columnIndex5 = CursorUtil.getColumnIndex(cursorQuery, "interval_duration");
                    int columnIndex6 = CursorUtil.getColumnIndex(cursorQuery, "flex_duration");
                    int columnIndex7 = CursorUtil.getColumnIndex(cursorQuery, "run_attempt_count");
                    int columnIndex8 = CursorUtil.getColumnIndex(cursorQuery, "backoff_policy");
                    int columnIndex9 = CursorUtil.getColumnIndex(cursorQuery, "backoff_delay_duration");
                    int columnIndex10 = CursorUtil.getColumnIndex(cursorQuery, "last_enqueue_time");
                    int columnIndex11 = CursorUtil.getColumnIndex(cursorQuery, "period_count");
                    int columnIndex12 = CursorUtil.getColumnIndex(cursorQuery, "generation");
                    int columnIndex13 = CursorUtil.getColumnIndex(cursorQuery, "next_schedule_time_override");
                    int columnIndex14 = CursorUtil.getColumnIndex(cursorQuery, DownloadService.KEY_STOP_REASON);
                    int columnIndex15 = CursorUtil.getColumnIndex(cursorQuery, "required_network_type");
                    int columnIndex16 = CursorUtil.getColumnIndex(cursorQuery, "required_network_request");
                    int columnIndex17 = CursorUtil.getColumnIndex(cursorQuery, "requires_charging");
                    int columnIndex18 = CursorUtil.getColumnIndex(cursorQuery, "requires_device_idle");
                    int columnIndex19 = CursorUtil.getColumnIndex(cursorQuery, "requires_battery_not_low");
                    int columnIndex20 = CursorUtil.getColumnIndex(cursorQuery, "requires_storage_not_low");
                    int columnIndex21 = CursorUtil.getColumnIndex(cursorQuery, "trigger_content_update_delay");
                    int columnIndex22 = CursorUtil.getColumnIndex(cursorQuery, "trigger_max_content_delay");
                    int columnIndex23 = CursorUtil.getColumnIndex(cursorQuery, "content_uri_triggers");
                    HashMap map = new HashMap();
                    int i27 = columnIndex13;
                    HashMap map2 = new HashMap();
                    while (cursorQuery.moveToNext()) {
                        int i28 = columnIndex12;
                        String string = cursorQuery.getString(columnIndex);
                        if (map.containsKey(string)) {
                            i26 = columnIndex11;
                        } else {
                            i26 = columnIndex11;
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorQuery.getString(columnIndex);
                        if (!map2.containsKey(string2)) {
                            map2.put(string2, new ArrayList());
                        }
                        columnIndex12 = i28;
                        columnIndex11 = i26;
                    }
                    int i29 = columnIndex11;
                    int i30 = columnIndex12;
                    int i31 = -1;
                    cursorQuery.moveToPosition(-1);
                    RawWorkInfoDao_Impl.this.__fetchRelationshipWorkTagAsjavaLangString(map);
                    RawWorkInfoDao_Impl.this.__fetchRelationshipWorkProgressAsandroidxWorkData(map2);
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string3 = columnIndex == i31 ? null : cursorQuery.getString(columnIndex);
                        WorkInfo.State stateIntToState = columnIndex2 == i31 ? null : WorkTypeConverters.intToState(cursorQuery.getInt(columnIndex2));
                        Data dataFromByteArray = columnIndex3 == i31 ? null : Data.fromByteArray(cursorQuery.getBlob(columnIndex3));
                        long j3 = columnIndex4 == i31 ? 0L : cursorQuery.getLong(columnIndex4);
                        long j4 = columnIndex5 == i31 ? 0L : cursorQuery.getLong(columnIndex5);
                        long j5 = columnIndex6 == i31 ? 0L : cursorQuery.getLong(columnIndex6);
                        int i32 = columnIndex7 == i31 ? 0 : cursorQuery.getInt(columnIndex7);
                        BackoffPolicy backoffPolicyIntToBackoffPolicy = columnIndex8 == i31 ? null : WorkTypeConverters.intToBackoffPolicy(cursorQuery.getInt(columnIndex8));
                        long j6 = columnIndex9 == i31 ? 0L : cursorQuery.getLong(columnIndex9);
                        long j7 = columnIndex10 == i31 ? 0L : cursorQuery.getLong(columnIndex10);
                        int i33 = i29;
                        if (i33 == i31) {
                            int i34 = i30;
                            i = columnIndex2;
                            i2 = i34;
                            i3 = 0;
                        } else {
                            int i35 = i30;
                            i = columnIndex2;
                            i2 = i35;
                            i3 = cursorQuery.getInt(i33);
                        }
                        if (i2 == i31) {
                            int i36 = i27;
                            i4 = i2;
                            i5 = i36;
                            i6 = 0;
                        } else {
                            int i37 = cursorQuery.getInt(i2);
                            int i38 = i27;
                            i4 = i2;
                            i5 = i38;
                            i6 = i37;
                        }
                        if (i5 == i31) {
                            int i39 = columnIndex14;
                            i7 = i5;
                            i8 = i39;
                            j = 0;
                        } else {
                            j = cursorQuery.getLong(i5);
                            int i40 = columnIndex14;
                            i7 = i5;
                            i8 = i40;
                        }
                        if (i8 == i31) {
                            int i41 = columnIndex15;
                            i9 = i8;
                            i10 = i41;
                            i11 = 0;
                        } else {
                            int i42 = cursorQuery.getInt(i8);
                            int i43 = columnIndex15;
                            i9 = i8;
                            i10 = i43;
                            i11 = i42;
                        }
                        if (i10 == i31) {
                            int i44 = columnIndex16;
                            i12 = i10;
                            i13 = i44;
                            networkType = null;
                        } else {
                            NetworkType networkTypeIntToNetworkType = WorkTypeConverters.intToNetworkType(cursorQuery.getInt(i10));
                            int i45 = columnIndex16;
                            i12 = i10;
                            i13 = i45;
                            networkType = networkTypeIntToNetworkType;
                        }
                        if (i13 == i31) {
                            int i46 = columnIndex17;
                            i14 = i13;
                            i15 = i46;
                            networkRequestCompat = null;
                        } else {
                            NetworkRequestCompat networkRequest$work_runtime_release = WorkTypeConverters.toNetworkRequest$work_runtime_release(cursorQuery.getBlob(i13));
                            int i47 = columnIndex17;
                            i14 = i13;
                            i15 = i47;
                            networkRequestCompat = networkRequest$work_runtime_release;
                        }
                        if (i15 == i31) {
                            int i48 = columnIndex18;
                            i16 = i15;
                            i17 = i48;
                            z = false;
                        } else {
                            boolean z5 = cursorQuery.getInt(i15) != 0;
                            int i49 = columnIndex18;
                            i16 = i15;
                            i17 = i49;
                            z = z5;
                        }
                        if (i17 == i31) {
                            int i50 = columnIndex19;
                            i18 = i17;
                            i19 = i50;
                            z2 = false;
                        } else {
                            boolean z6 = cursorQuery.getInt(i17) != 0;
                            int i51 = columnIndex19;
                            i18 = i17;
                            i19 = i51;
                            z2 = z6;
                        }
                        if (i19 == i31) {
                            int i52 = columnIndex20;
                            i20 = i19;
                            i21 = i52;
                            z3 = false;
                        } else {
                            boolean z7 = cursorQuery.getInt(i19) != 0;
                            int i53 = columnIndex20;
                            i20 = i19;
                            i21 = i53;
                            z3 = z7;
                        }
                        if (i21 == i31) {
                            int i54 = columnIndex21;
                            i22 = i21;
                            i23 = i54;
                            z4 = false;
                        } else {
                            boolean z8 = cursorQuery.getInt(i21) != 0;
                            int i55 = columnIndex21;
                            i22 = i21;
                            i23 = i55;
                            z4 = z8;
                        }
                        if (i23 == i31) {
                            int i56 = columnIndex22;
                            i24 = i23;
                            i25 = i56;
                            j2 = 0;
                        } else {
                            j2 = cursorQuery.getLong(i23);
                            int i57 = columnIndex22;
                            i24 = i23;
                            i25 = i57;
                        }
                        int i58 = columnIndex23;
                        int i59 = i25;
                        HashMap map3 = map;
                        arrayList.add(new WorkSpec.WorkInfoPojo(string3, stateIntToState, dataFromByteArray, j3, j4, j5, new Constraints(networkRequestCompat, networkType, z, z2, z3, z4, j2, i25 != i31 ? cursorQuery.getLong(i25) : 0L, i58 == i31 ? null : WorkTypeConverters.byteArrayToSetOfTriggers(cursorQuery.getBlob(i58))), i32, backoffPolicyIntToBackoffPolicy, j6, j7, i3, i6, j, i11, (ArrayList) map.get(cursorQuery.getString(columnIndex)), (ArrayList) map2.get(cursorQuery.getString(columnIndex))));
                        columnIndex23 = i58;
                        columnIndex2 = i;
                        i30 = i4;
                        i27 = i7;
                        columnIndex14 = i9;
                        columnIndex15 = i12;
                        columnIndex16 = i14;
                        columnIndex17 = i16;
                        columnIndex18 = i18;
                        columnIndex19 = i20;
                        columnIndex20 = i22;
                        columnIndex21 = i24;
                        columnIndex22 = i59;
                        i29 = i33;
                        map = map3;
                        i31 = -1;
                    }
                    cursorQuery.close();
                    return arrayList;
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
        });
    }
}
