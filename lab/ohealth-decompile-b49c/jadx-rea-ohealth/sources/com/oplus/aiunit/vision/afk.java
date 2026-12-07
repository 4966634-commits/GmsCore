package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.database.Cursor;
import androidx.sqlite.db.SimpleSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteQueryBuilder;
import com.heytap.databaseengine.model.MetadataUnit;
import com.heytap.databaseengine.option.DataReadOption;
import com.heytap.databaseengine.option.DataReadOptionV2;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.databaseengineservice.db.table.sportrecord.DBSportMetadata;
import com.heytap.health.core.widget.charts.utils.SlicePageUtil;
import com.heytap.sporthealth.blib.Consistents;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class afk extends e8k<DBSportMetadata, MetadataUnit> {
    public final pek d = this.c.R0();

    @Override // com.oplus.aiunit.vision.e8k
    public List<MetadataUnit> g(List<DBSportMetadata> list, DataReadOption dataReadOption) {
        if (l80.b(list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DBSportMetadata dBSportMetadata : list) {
            MetadataUnit metadataUnit = new MetadataUnit();
            metadataUnit.setSsoid(dBSportMetadata.getSsoid());
            metadataUnit.setDataClient(dBSportMetadata.getDataClient());
            metadataUnit.setClientModel(dBSportMetadata.getClientModel());
            metadataUnit.setStartTimestamp(dBSportMetadata.getStartTimestamp());
            metadataUnit.setEndTimestamp(dBSportMetadata.getEndTimestamp());
            metadataUnit.setClientDataId(dBSportMetadata.getClientDataId());
            metadataUnit.setSportMode(dBSportMetadata.getSportMode());
            metadataUnit.setType(dBSportMetadata.getType());
            metadataUnit.setValue(dBSportMetadata.getValue());
            metadataUnit.setSportName(dBSportMetadata.getSportName());
            metadataUnit.setAbnormalTrack(dBSportMetadata.getAbnormalTrack());
            metadataUnit.setExtension(dBSportMetadata.getExtension());
            arrayList.add(metadataUnit);
        }
        return arrayList;
    }

    @Override // com.oplus.aiunit.vision.e8k
    @SuppressLint({"Range"})
    public List<DBSportMetadata> k(DataReadOption dataReadOption) {
        Map<Integer, Integer> readConfig;
        Map<String, String> readCondition;
        List<String> list;
        boolean readValidCountData;
        long jMax = Math.max(dataReadOption.getStartTime(), SlicePageUtil.CHART_DETAILS_START_TIME);
        long endTime = dataReadOption.getEndTime();
        int readSportMode = dataReadOption.getReadSportMode();
        String ssoid = dataReadOption.getSsoid();
        int groupUnitType = dataReadOption.getGroupUnitType();
        int anchor = dataReadOption.getAnchor();
        int count = dataReadOption.getCount();
        int sortOrder = dataReadOption.getSortOrder();
        String dataReadType = dataReadOption.getDataReadType();
        if (dataReadType == null) {
            dataReadType = "";
        }
        if (dataReadOption instanceof DataReadOptionV2) {
            DataReadOptionV2 dataReadOptionV2 = (DataReadOptionV2) dataReadOption;
            readConfig = dataReadOptionV2.getReadConfig();
            readValidCountData = dataReadOptionV2.getReadValidCountData();
            List<String> deviceCategoryList = dataReadOptionV2.getDeviceCategoryList();
            readCondition = dataReadOptionV2.getReadCondition();
            list = deviceCategoryList;
        } else {
            readConfig = null;
            readCondition = null;
            list = null;
            readValidCountData = false;
        }
        wm4.c("SportMetadataStore", "readSportHealthData: type is " + dataReadOption.getDataTable() + ", interval: " + jMax + Consistents.SPLIT_DOS + endTime + ", readDataType: " + dataReadType + ", group:" + groupUnitType + ", read config map:" + readConfig + ", anchor:" + anchor + ", count:" + count + ", deviceCategoryList:" + list + ", user:" + ssoid);
        Integer numO = o(readConfig);
        if (numO != null) {
            return v(ssoid, jMax, endTime, readSportMode, sortOrder, anchor, count, numO.intValue(), list, readCondition);
        }
        List<String> list2 = list;
        ArrayList arrayList = new ArrayList();
        if (groupUnitType < 1) {
            StringBuilder sb = new StringBuilder();
            sb.append(" start_timestamp ");
            sb.append(sortOrder == 1 ? DBHealthReviewPlan.DESC : "asc");
            String string = sb.toString();
            if (count > 0) {
                string = string + " limit " + anchor + Consistents.CONTACT_DOS + count;
            }
            return this.d.b(q(ssoid, jMax, endTime, readSportMode, string, list2));
        }
        String str = dataReadOption.getSortOrder() == 0 ? " asc" : " desc";
        String strB = e4l.b(groupUnitType, 0, DBSportMetadata.TABLE_NAME);
        if ("sport_mode_ratio".equals(dataReadType)) {
            strB = strB + ", sport_mode";
        }
        String str2 = " start_timestamp " + str;
        if (count > 0 && !readValidCountData) {
            str2 = str2 + " limit " + anchor + Consistents.CONTACT_DOS + count;
        }
        String str3 = strB;
        Map<Integer, Integer> map = readConfig;
        SupportSQLiteQuery supportSQLiteQueryR = r(map, ssoid, jMax, endTime, readSportMode, str3, str2, list2);
        wm4.a("SportMetadataStore", "readSportMetadata query str:" + supportSQLiteQueryR.getQuery() + ", who is " + ssoid);
        try {
            Cursor cursorG = this.d.g(supportSQLiteQueryR);
            if (cursorG != null) {
                try {
                    if (cursorG.moveToFirst()) {
                        do {
                            DBSportMetadata dBSportMetadata = new DBSportMetadata();
                            dBSportMetadata.setSsoid(cursorG.getString(cursorG.getColumnIndex("ssoid")));
                            dBSportMetadata.setDataClient(cursorG.getString(cursorG.getColumnIndex("data_client")));
                            dBSportMetadata.setClientModel(cursorG.getString(cursorG.getColumnIndex("client_model")));
                            dBSportMetadata.setStartTimestamp(cursorG.getLong(cursorG.getColumnIndex("start_timestamp")));
                            dBSportMetadata.setEndTimestamp(cursorG.getLong(cursorG.getColumnIndex("end_timestamp")));
                            dBSportMetadata.setClientDataId(cursorG.getString(cursorG.getColumnIndex("client_data_id")));
                            dBSportMetadata.setSportMode(cursorG.getInt(cursorG.getColumnIndex("sport_mode")));
                            dBSportMetadata.setSportName(cursorG.getString(cursorG.getColumnIndex(DBSportMetadata.SPORT_NAME)));
                            dBSportMetadata.setAbnormalTrack(cursorG.getInt(cursorG.getColumnIndex(DBSportMetadata.ABNORMAL_TRACK)));
                            s(arrayList, dBSportMetadata, map, cursorG);
                        } while (cursorG.moveToNext());
                    }
                } finally {
                }
            }
            if (cursorG != null) {
                cursorG.close();
            }
        } catch (Exception e) {
            wm4.b("SportMetadataStore", "readSportMetadata e:" + e.getMessage());
        }
        wm4.a("SportMetadataStore", "readSportMetadata data:" + arrayList);
        return (!readValidCountData || count <= 0) ? arrayList : u(arrayList, t(arrayList), map, anchor, count);
    }

    @SuppressLint({"Range"})
    public final void n(List<DBSportMetadata> list, Cursor cursor, Integer num, String str, DBSportMetadata dBSportMetadata) throws NumberFormatException {
        String string = cursor.getString(cursor.getColumnIndex(str));
        if (string != null) {
            double d = Double.parseDouble(string);
            if (d > -2.0d) {
                wm4.a("SportMetadataStore", "type:" + num + ", validValue:" + d);
                list.add(dBSportMetadata);
            }
        }
    }

    public final Integer o(Map<Integer, Integer> map) {
        Integer key = null;
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                if (entry.getValue() != null && entry.getValue().intValue() == 115) {
                    if (key != null) {
                        wm4.d("SportMetadataStore", "SPORT_METADATA_DAILY_LATEST only supports one type, ignore type:" + entry.getKey());
                    } else {
                        key = entry.getKey();
                    }
                }
            }
        }
        return key;
    }

    public final String p(Map.Entry<Integer, Integer> entry) {
        int iIntValue = entry.getKey().intValue();
        int iIntValue2 = entry.getValue().intValue();
        if (iIntValue2 == 1) {
            return "sum(case when abnormal_track = 0 and type = " + iIntValue + " then value end) as '" + iIntValue + "_value'";
        }
        if (iIntValue2 == 2) {
            return "count(case when abnormal_track = 0 and type = " + iIntValue + " then 1 end) as '" + iIntValue + "_value'";
        }
        if (iIntValue2 == 3) {
            return "avg(case when abnormal_track = 0 and type = " + iIntValue + " then value end) as '" + iIntValue + "_value'";
        }
        if (iIntValue2 == 4) {
            return "max(case when abnormal_track = 0 and type = " + iIntValue + " then value end) as '" + iIntValue + "_value'";
        }
        if (iIntValue2 != 5) {
            return "(case when abnormal_track = 0 and type = " + iIntValue + " then value end) as '" + iIntValue + "_value'";
        }
        return "min(case when abnormal_track = 0 and type = " + iIntValue + " then value end) as '" + iIntValue + "_value'";
    }

    public final SupportSQLiteQuery q(String str, long j, long j2, int i, String str2, List<String> list) {
        String str3;
        Object[] objArr;
        String strE = e4l.e(i);
        if (l80.b(list)) {
            str3 = "ssoid = ? and start_timestamp between ? and ? and sport_mode" + strE;
            objArr = new Object[]{str, Long.valueOf(j), Long.valueOf(j2)};
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (i2 > 0) {
                    sb.append(Consistents.CONTACT_DOS);
                }
                sb.append("?");
            }
            str3 = "ssoid = ? and start_timestamp between ? and ? and sport_mode" + strE + " and client_model in(" + ((Object) sb) + ")";
            objArr = new Object[list.size() + 3];
            objArr[0] = str;
            objArr[1] = Long.valueOf(j);
            objArr[2] = Long.valueOf(j2);
            for (int i3 = 0; i3 < list.size(); i3++) {
                objArr[i3 + 3] = list.get(i3);
            }
        }
        return SupportSQLiteQueryBuilder.builder(DBSportMetadata.TABLE_NAME).orderBy(str2).selection(str3, objArr).create();
    }

    public final SupportSQLiteQuery r(Map<Integer, Integer> map, String str, long j, long j2, int i, String str2, String str3, List<String> list) {
        String str4;
        Object[] objArr;
        String[] strArr = {"ssoid", "data_client", "client_model", "start_timestamp", "end_timestamp", "client_data_id", "sport_mode", DBSportMetadata.SPORT_NAME, DBSportMetadata.ABNORMAL_TRACK, "extension"};
        ArrayList arrayList = new ArrayList();
        if (map == null || map.isEmpty()) {
            arrayList.add("type");
            arrayList.add("value");
        } else {
            Iterator<Map.Entry<Integer, Integer>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(p(it.next()));
            }
        }
        String[] strArr2 = new String[arrayList.size() + 10];
        System.arraycopy(arrayList.toArray(new String[0]), 0, strArr2, 0, arrayList.size());
        System.arraycopy(strArr, 0, strArr2, arrayList.size(), 10);
        String strE = e4l.e(i);
        if (l80.b(list)) {
            str4 = "ssoid = ? and start_timestamp between ? and ? and sport_mode" + strE;
            objArr = new Object[]{str, Long.valueOf(j), Long.valueOf(j2)};
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (i2 > 0) {
                    sb.append(Consistents.CONTACT_DOS);
                }
                sb.append("?");
            }
            str4 = "ssoid = ? and start_timestamp between ? and ? and sport_mode" + strE + " and client_model in(" + ((Object) sb) + ")";
            objArr = new Object[list.size() + 3];
            objArr[0] = str;
            objArr[1] = Long.valueOf(j);
            objArr[2] = Long.valueOf(j2);
            for (int i3 = 0; i3 < list.size(); i3++) {
                objArr[i3 + 3] = list.get(i3);
            }
        }
        return SupportSQLiteQueryBuilder.builder(DBSportMetadata.TABLE_NAME).columns(strArr2).groupBy(str2).orderBy(str3).selection(str4, objArr).create();
    }

    @SuppressLint({"Range"})
    public final void s(List<DBSportMetadata> list, DBSportMetadata dBSportMetadata, Map<Integer, Integer> map, Cursor cursor) throws NumberFormatException {
        if (map == null || map.isEmpty()) {
            dBSportMetadata.setType(cursor.getInt(cursor.getColumnIndex("type")));
            dBSportMetadata.setValue(cursor.getDouble(cursor.getColumnIndex("value")));
            n(list, cursor, Integer.valueOf(cursor.getInt(cursor.getColumnIndex("type"))), "value_value", dBSportMetadata);
            return;
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            DBSportMetadata dBSportMetadataCopyData = dBSportMetadata.copyData();
            dBSportMetadataCopyData.setType(entry.getKey().intValue());
            dBSportMetadataCopyData.setValue(cursor.getDouble(cursor.getColumnIndex(entry.getKey() + "_value")));
            n(list, cursor, entry.getKey(), entry.getKey() + "_value", dBSportMetadataCopyData);
        }
    }

    public final ConcurrentHashMap<Integer, List<DBSportMetadata>> t(List<DBSportMetadata> list) {
        ConcurrentHashMap<Integer, List<DBSportMetadata>> concurrentHashMap = new ConcurrentHashMap<>();
        if (!l80.b(list)) {
            for (DBSportMetadata dBSportMetadata : list) {
                List<DBSportMetadata> list2 = concurrentHashMap.get(Integer.valueOf(dBSportMetadata.getType()));
                if (list2 != null) {
                    list2.add(dBSportMetadata);
                } else {
                    concurrentHashMap.put(Integer.valueOf(dBSportMetadata.getType()), new ArrayList(Collections.singletonList(dBSportMetadata)));
                }
            }
        }
        return concurrentHashMap;
    }

    public final List<DBSportMetadata> u(List<DBSportMetadata> list, ConcurrentHashMap<Integer, List<DBSportMetadata>> concurrentHashMap, Map<Integer, Integer> map, int i, int i2) {
        if (map == null || map.isEmpty()) {
            return list.size() <= i ? list : list.size() >= i + i2 ? list.subList(i, i2) : list.subList(i, list.size());
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = map.keySet().iterator();
        while (it.hasNext()) {
            List<DBSportMetadata> list2 = concurrentHashMap.get(it.next());
            if (!l80.b(list2) && list2.size() > i) {
                if (list2.size() >= i + i2) {
                    arrayList.addAll(list2.subList(i, i2));
                } else {
                    arrayList.addAll(list2.subList(i, list2.size()));
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<DBSportMetadata> v(String str, long j, long j2, int i, int i2, int i3, int i4, int i5, List<String> list, Map<String, String> map) {
        Integer numValueOf;
        Double dValueOf;
        String strE = e4l.e(i);
        boolean zB = l80.b(list);
        StringBuilder sb = new StringBuilder();
        if (!zB) {
            for (int i6 = 0; i6 < list.size(); i6++) {
                if (i6 > 0) {
                    sb.append(Consistents.CONTACT_DOS);
                }
                sb.append("?");
            }
        }
        String str2 = zB ? "" : " and m.client_model in(" + ((Object) sb) + ")";
        String str3 = zB ? "" : " and t.client_model in(" + ((Object) sb) + ")";
        String str4 = i2 == 0 ? "asc" : DBHealthReviewPlan.DESC;
        if (map != null) {
            boolean zContainsKey = map.containsKey("require_sibling_type");
            boolean zContainsKey2 = map.containsKey("require_sibling_value");
            if (zContainsKey || zContainsKey2) {
                String str5 = map.get("require_sibling_type");
                String str6 = map.get("require_sibling_value");
                if (str5 == null || str5.isEmpty() || str6 == null || str6.isEmpty()) {
                    wm4.b("SportMetadataStore", "readDailyLatest incomplete sibling condition, abort unfiltered query:" + map);
                    return new ArrayList();
                }
                try {
                    numValueOf = Integer.valueOf(Integer.parseInt(str5));
                    dValueOf = Double.valueOf(Double.parseDouble(str6));
                } catch (NumberFormatException e) {
                    wm4.b("SportMetadataStore", "readDailyLatest invalid sibling condition, abort unfiltered query:" + map + ", e:" + e.getMessage());
                    return new ArrayList();
                }
            } else {
                numValueOf = null;
                dValueOf = null;
            }
        }
        boolean z = (numValueOf == null || dValueOf == null) ? false : true;
        String str7 = z ? " and exists(select 1 from DBSportMetadata s where s.ssoid = m.ssoid and s.data_client = m.data_client and s.client_data_id = m.client_data_id and s.start_timestamp = m.start_timestamp and s.type = ? and s.value = ? and s.abnormal_track = 0)" : "";
        StringBuilder sb2 = new StringBuilder();
        sb2.append("select t.ssoid, t.data_client, t.client_model, t.start_timestamp, t.end_timestamp,");
        sb2.append(" t.client_data_id, t.sport_mode, t.sport_name, t.abnormal_track, t.extension,");
        sb2.append(" t.type, t.value");
        sb2.append(" from ");
        sb2.append(DBSportMetadata.TABLE_NAME);
        sb2.append(" t ");
        sb2.append("inner join (");
        sb2.append("select ");
        sb2.append("strftime('%Y%m%d', datetime(m.start_timestamp/1000, 'unixepoch', 'localtime'))");
        sb2.append(" as day_key, max(m.start_timestamp) as max_start ");
        sb2.append("from ");
        sb2.append(DBSportMetadata.TABLE_NAME);
        sb2.append(" m ");
        sb2.append("where m.ssoid = ? and m.start_timestamp between ? and ? and m.type = ? ");
        sb2.append("and m.abnormal_track = 0 and m.sport_mode");
        sb2.append(strE);
        sb2.append(str2);
        sb2.append(str7);
        sb2.append(" group by day_key order by max_start ");
        sb2.append(str4);
        if (i4 > 0) {
            sb2.append(" limit ");
            sb2.append(i3);
            sb2.append(Consistents.CONTACT_DOS);
            sb2.append(i4);
        }
        sb2.append(") d on ");
        sb2.append("strftime('%Y%m%d', datetime(t.start_timestamp/1000, 'unixepoch', 'localtime'))");
        sb2.append(" = d.day_key and t.start_timestamp = d.max_start ");
        sb2.append("where t.ssoid = ? and t.type = ? and t.abnormal_track = 0 ");
        sb2.append("and t.sport_mode");
        sb2.append(strE);
        sb2.append(str3);
        sb2.append(" order by t.start_timestamp ");
        sb2.append(str4);
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        arrayList.add(Long.valueOf(j));
        arrayList.add(Long.valueOf(j2));
        arrayList.add(Integer.valueOf(i5));
        if (!zB) {
            arrayList.addAll(list);
        }
        if (z) {
            arrayList.add(numValueOf);
            arrayList.add(dValueOf);
        }
        arrayList.add(str);
        arrayList.add(Integer.valueOf(i5));
        if (!zB) {
            arrayList.addAll(list);
        }
        SimpleSQLiteQuery simpleSQLiteQuery = new SimpleSQLiteQuery(sb2.toString(), arrayList.toArray());
        wm4.a("SportMetadataStore", "readDailyLatest sql:" + simpleSQLiteQuery.getQuery() + ", type:" + i5 + ", siblingType:" + numValueOf + ", siblingValue:" + dValueOf + ", who:" + str);
        try {
            List<DBSportMetadata> listB = this.d.b(simpleSQLiteQuery);
            StringBuilder sb3 = new StringBuilder();
            sb3.append("readDailyLatest size:");
            sb3.append(listB == null ? 0 : listB.size());
            wm4.a("SportMetadataStore", sb3.toString());
            return listB == null ? new ArrayList() : listB;
        } catch (Exception e2) {
            wm4.b("SportMetadataStore", "readDailyLatest e:" + e2.getMessage());
            return new ArrayList();
        }
    }
}
