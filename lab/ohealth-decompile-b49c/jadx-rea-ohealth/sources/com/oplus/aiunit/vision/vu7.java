package com.oplus.aiunit.vision;

import androidx.annotation.NonNull;
import androidx.room.EntityDeleteOrUpdateAdapter;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.fitness.DBFitPlan;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class vu7 implements nu7 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBFitPlan> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBFitPlan> c = new b();

    public class a extends EntityInsertAdapter<DBFitPlan> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBFitPlan dBFitPlan) {
            sQLiteStatement.mo4745bindLong(1, dBFitPlan.getId());
            if (dBFitPlan.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBFitPlan.getSsoid());
            }
            if (dBFitPlan.getPlanId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBFitPlan.getPlanId());
            }
            if (dBFitPlan.getPlanName() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBFitPlan.getPlanName());
            }
            if (dBFitPlan.getPlanDetail() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBFitPlan.getPlanDetail());
            }
            sQLiteStatement.mo4745bindLong(6, dBFitPlan.getLastTrainTime());
            sQLiteStatement.mo4745bindLong(7, dBFitPlan.getNumber());
            sQLiteStatement.mo4745bindLong(8, dBFitPlan.getTrainType());
            if (dBFitPlan.getFinishedCourse() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBFitPlan.getFinishedCourse());
            }
            sQLiteStatement.mo4745bindLong(10, dBFitPlan.getTotalCalorie());
            sQLiteStatement.mo4745bindLong(11, dBFitPlan.getDifficultyLevel());
            sQLiteStatement.mo4745bindLong(12, dBFitPlan.getTheoryCalorie());
            sQLiteStatement.mo4745bindLong(13, dBFitPlan.getTotalDuration());
            sQLiteStatement.mo4745bindLong(14, dBFitPlan.getTheoryDuration());
            if (dBFitPlan.getImageUrlDetail() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBFitPlan.getImageUrlDetail());
            }
            if (dBFitPlan.getImageUrlList() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBFitPlan.getImageUrlList());
            }
            if (dBFitPlan.getImageUrlJoined() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBFitPlan.getImageUrlJoined());
            }
            sQLiteStatement.mo4745bindLong(18, dBFitPlan.getJoinTime());
            sQLiteStatement.mo4745bindLong(19, dBFitPlan.getUpdateTime());
            sQLiteStatement.mo4745bindLong(20, dBFitPlan.getModifiedTime());
            sQLiteStatement.mo4745bindLong(21, dBFitPlan.getSyncStatus());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBFitPlan` (`_id`,`ssoid`,`plan_id`,`plan_name`,`plan_detail`,`last_train_time`,`number`,`train_type`,`finished_course`,`total_calorie`,`difficulty_level`,`theory_calorie`,`total_duration`,`theory_duration`,`image_url_detail`,`image_url_list`,`image_url_joined`,`join_time`,`update_time`,`modified_time`,`sync_status`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBFitPlan> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBFitPlan dBFitPlan) {
            sQLiteStatement.mo4745bindLong(1, dBFitPlan.getId());
            if (dBFitPlan.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBFitPlan.getSsoid());
            }
            if (dBFitPlan.getPlanId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBFitPlan.getPlanId());
            }
            if (dBFitPlan.getPlanName() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBFitPlan.getPlanName());
            }
            if (dBFitPlan.getPlanDetail() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBFitPlan.getPlanDetail());
            }
            sQLiteStatement.mo4745bindLong(6, dBFitPlan.getLastTrainTime());
            sQLiteStatement.mo4745bindLong(7, dBFitPlan.getNumber());
            sQLiteStatement.mo4745bindLong(8, dBFitPlan.getTrainType());
            if (dBFitPlan.getFinishedCourse() == null) {
                sQLiteStatement.mo4746bindNull(9);
            } else {
                sQLiteStatement.mo4747bindText(9, dBFitPlan.getFinishedCourse());
            }
            sQLiteStatement.mo4745bindLong(10, dBFitPlan.getTotalCalorie());
            sQLiteStatement.mo4745bindLong(11, dBFitPlan.getDifficultyLevel());
            sQLiteStatement.mo4745bindLong(12, dBFitPlan.getTheoryCalorie());
            sQLiteStatement.mo4745bindLong(13, dBFitPlan.getTotalDuration());
            sQLiteStatement.mo4745bindLong(14, dBFitPlan.getTheoryDuration());
            if (dBFitPlan.getImageUrlDetail() == null) {
                sQLiteStatement.mo4746bindNull(15);
            } else {
                sQLiteStatement.mo4747bindText(15, dBFitPlan.getImageUrlDetail());
            }
            if (dBFitPlan.getImageUrlList() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBFitPlan.getImageUrlList());
            }
            if (dBFitPlan.getImageUrlJoined() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBFitPlan.getImageUrlJoined());
            }
            sQLiteStatement.mo4745bindLong(18, dBFitPlan.getJoinTime());
            sQLiteStatement.mo4745bindLong(19, dBFitPlan.getUpdateTime());
            sQLiteStatement.mo4745bindLong(20, dBFitPlan.getModifiedTime());
            sQLiteStatement.mo4745bindLong(21, dBFitPlan.getSyncStatus());
            sQLiteStatement.mo4745bindLong(22, dBFitPlan.getId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBFitPlan` SET `_id` = ?,`ssoid` = ?,`plan_id` = ?,`plan_name` = ?,`plan_detail` = ?,`last_train_time` = ?,`number` = ?,`train_type` = ?,`finished_course` = ?,`total_calorie` = ?,`difficulty_level` = ?,`theory_calorie` = ?,`total_duration` = ?,`theory_duration` = ?,`image_url_detail` = ?,`image_url_list` = ?,`image_url_joined` = ?,`join_time` = ?,`update_time` = ?,`modified_time` = ?,`sync_status` = ? WHERE `_id` = ?";
        }
    }

    public vu7(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List i(String str, long j, int i, int i2, SQLiteConnection sQLiteConnection) {
        int i3;
        String text;
        String text2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBFitPlan where ssoid = ? and sync_status = 0 and total_calorie != 0 and _id > ? order by case when ? = 1 then _id end desc, case when ? = 0 then _id end asc limit ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, j);
            long j2 = i;
            sQLiteStatementPrepare.mo4745bindLong(3, j2);
            sQLiteStatementPrepare.mo4745bindLong(4, j2);
            sQLiteStatementPrepare.mo4745bindLong(5, i2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "plan_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitPlanTable.PLAN_NAME);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitPlanTable.PLAN_DETAIL);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_train_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "number");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_type");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitPlanTable.FINISHED_COURSE);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_calorie");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "difficulty_level");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "theory_calorie");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "theory_duration");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitPlanTable.IMAGE_URL_DETAIL);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitPlanTable.IMAGE_URL_LIST);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitPlanTable.IMAGE_URL_JOINED);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "join_time");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_time");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBFitPlan dBFitPlan = new DBFitPlan();
                int i4 = columnIndexOrThrow13;
                int i5 = columnIndexOrThrow14;
                dBFitPlan.setId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBFitPlan.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBFitPlan.setPlanId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBFitPlan.setPlanName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBFitPlan.setPlanDetail(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i6 = columnIndexOrThrow2;
                int i7 = columnIndexOrThrow3;
                dBFitPlan.setLastTrainTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBFitPlan.setNumber((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBFitPlan.setTrainType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBFitPlan.setFinishedCourse(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBFitPlan.setTotalCalorie((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBFitPlan.setDifficultyLevel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBFitPlan.setTheoryCalorie((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBFitPlan.setTotalDuration((int) sQLiteStatementPrepare.getLong(i4));
                int i8 = columnIndexOrThrow4;
                columnIndexOrThrow14 = i5;
                int i9 = columnIndexOrThrow5;
                dBFitPlan.setTheoryDuration((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i10 = columnIndexOrThrow15;
                dBFitPlan.setImageUrlDetail(sQLiteStatementPrepare.isNull(i10) ? null : sQLiteStatementPrepare.getText(i10));
                int i11 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i11)) {
                    i3 = columnIndexOrThrow;
                    text = null;
                } else {
                    i3 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(i11);
                }
                dBFitPlan.setImageUrlList(text);
                int i12 = columnIndexOrThrow17;
                if (sQLiteStatementPrepare.isNull(i12)) {
                    columnIndexOrThrow17 = i12;
                    text2 = null;
                } else {
                    columnIndexOrThrow17 = i12;
                    text2 = sQLiteStatementPrepare.getText(i12);
                }
                dBFitPlan.setImageUrlJoined(text2);
                int i13 = columnIndexOrThrow18;
                columnIndexOrThrow16 = i11;
                dBFitPlan.setJoinTime(sQLiteStatementPrepare.getLong(i13));
                int i14 = columnIndexOrThrow19;
                int i15 = columnIndexOrThrow6;
                dBFitPlan.setUpdateTime(sQLiteStatementPrepare.getLong(i14));
                int i16 = columnIndexOrThrow20;
                int i17 = columnIndexOrThrow7;
                dBFitPlan.setModifiedTime(sQLiteStatementPrepare.getLong(i16));
                columnIndexOrThrow20 = i16;
                int i18 = columnIndexOrThrow21;
                dBFitPlan.setSyncStatus((int) sQLiteStatementPrepare.getLong(i18));
                arrayList2.add(dBFitPlan);
                columnIndexOrThrow7 = i17;
                columnIndexOrThrow19 = i14;
                columnIndexOrThrow13 = i4;
                columnIndexOrThrow2 = i6;
                arrayList = arrayList2;
                columnIndexOrThrow4 = i8;
                columnIndexOrThrow21 = i18;
                columnIndexOrThrow5 = i9;
                columnIndexOrThrow3 = i7;
                columnIndexOrThrow6 = i15;
                columnIndexOrThrow18 = i13;
                columnIndexOrThrow = i3;
                columnIndexOrThrow15 = i10;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List j(String str, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        String text;
        String text2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBFitPlan where ssoid = ? and train_type = ? order by join_time desc");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "plan_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitPlanTable.PLAN_NAME);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitPlanTable.PLAN_DETAIL);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_train_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "number");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_type");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitPlanTable.FINISHED_COURSE);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_calorie");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "difficulty_level");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "theory_calorie");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "theory_duration");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitPlanTable.IMAGE_URL_DETAIL);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitPlanTable.IMAGE_URL_LIST);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitPlanTable.IMAGE_URL_JOINED);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "join_time");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_time");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBFitPlan dBFitPlan = new DBFitPlan();
                int i3 = columnIndexOrThrow13;
                int i4 = columnIndexOrThrow14;
                dBFitPlan.setId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBFitPlan.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBFitPlan.setPlanId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBFitPlan.setPlanName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBFitPlan.setPlanDetail(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBFitPlan.setLastTrainTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBFitPlan.setNumber((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBFitPlan.setTrainType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBFitPlan.setFinishedCourse(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBFitPlan.setTotalCalorie((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBFitPlan.setDifficultyLevel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBFitPlan.setTheoryCalorie((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBFitPlan.setTotalDuration((int) sQLiteStatementPrepare.getLong(i3));
                int i7 = columnIndexOrThrow4;
                columnIndexOrThrow14 = i4;
                int i8 = columnIndexOrThrow5;
                dBFitPlan.setTheoryDuration((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i9 = columnIndexOrThrow15;
                dBFitPlan.setImageUrlDetail(sQLiteStatementPrepare.isNull(i9) ? null : sQLiteStatementPrepare.getText(i9));
                int i10 = columnIndexOrThrow16;
                if (sQLiteStatementPrepare.isNull(i10)) {
                    i2 = columnIndexOrThrow;
                    text = null;
                } else {
                    i2 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(i10);
                }
                dBFitPlan.setImageUrlList(text);
                int i11 = columnIndexOrThrow17;
                if (sQLiteStatementPrepare.isNull(i11)) {
                    columnIndexOrThrow17 = i11;
                    text2 = null;
                } else {
                    columnIndexOrThrow17 = i11;
                    text2 = sQLiteStatementPrepare.getText(i11);
                }
                dBFitPlan.setImageUrlJoined(text2);
                columnIndexOrThrow16 = i10;
                int i12 = columnIndexOrThrow18;
                dBFitPlan.setJoinTime(sQLiteStatementPrepare.getLong(i12));
                int i13 = columnIndexOrThrow19;
                int i14 = columnIndexOrThrow6;
                dBFitPlan.setUpdateTime(sQLiteStatementPrepare.getLong(i13));
                int i15 = columnIndexOrThrow20;
                int i16 = columnIndexOrThrow7;
                dBFitPlan.setModifiedTime(sQLiteStatementPrepare.getLong(i15));
                int i17 = columnIndexOrThrow21;
                dBFitPlan.setSyncStatus((int) sQLiteStatementPrepare.getLong(i17));
                arrayList2.add(dBFitPlan);
                columnIndexOrThrow = i2;
                columnIndexOrThrow15 = i9;
                columnIndexOrThrow18 = i12;
                columnIndexOrThrow13 = i3;
                columnIndexOrThrow2 = i5;
                arrayList = arrayList2;
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow21 = i17;
                columnIndexOrThrow6 = i14;
                columnIndexOrThrow19 = i13;
                columnIndexOrThrow7 = i16;
                columnIndexOrThrow20 = i15;
                columnIndexOrThrow5 = i8;
                columnIndexOrThrow3 = i6;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ DBFitPlan k(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBFitPlan where ssoid = ? and plan_id = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            if (str2 == null) {
                sQLiteStatementPrepare.mo4746bindNull(2);
            } else {
                sQLiteStatementPrepare.mo4747bindText(2, str2);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "plan_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitPlanTable.PLAN_NAME);
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitPlanTable.PLAN_DETAIL);
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_train_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "number");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_type");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitPlanTable.FINISHED_COURSE);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_calorie");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "difficulty_level");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "theory_calorie");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "theory_duration");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitPlanTable.IMAGE_URL_DETAIL);
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitPlanTable.IMAGE_URL_LIST);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitPlanTable.IMAGE_URL_JOINED);
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "join_time");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "update_time");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            DBFitPlan dBFitPlan = null;
            if (sQLiteStatementPrepare.step()) {
                DBFitPlan dBFitPlan2 = new DBFitPlan();
                dBFitPlan2.setId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBFitPlan2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBFitPlan2.setPlanId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBFitPlan2.setPlanName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBFitPlan2.setPlanDetail(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBFitPlan2.setLastTrainTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBFitPlan2.setNumber((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBFitPlan2.setTrainType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBFitPlan2.setFinishedCourse(sQLiteStatementPrepare.isNull(columnIndexOrThrow9) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow9));
                dBFitPlan2.setTotalCalorie((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBFitPlan2.setDifficultyLevel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBFitPlan2.setTheoryCalorie((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBFitPlan2.setTotalDuration((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBFitPlan2.setTheoryDuration((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                dBFitPlan2.setImageUrlDetail(sQLiteStatementPrepare.isNull(columnIndexOrThrow15) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow15));
                dBFitPlan2.setImageUrlList(sQLiteStatementPrepare.isNull(columnIndexOrThrow16) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow16));
                dBFitPlan2.setImageUrlJoined(sQLiteStatementPrepare.isNull(columnIndexOrThrow17) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow17));
                dBFitPlan2.setJoinTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow18));
                dBFitPlan2.setUpdateTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow19));
                dBFitPlan2.setModifiedTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow20));
                dBFitPlan2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow21));
                dBFitPlan = dBFitPlan2;
            }
            sQLiteStatementPrepare.close();
            return dBFitPlan;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long l(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_time) from DBFitPlan where ssoid = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            Long lValueOf = Long.valueOf(sQLiteStatementPrepare.step() ? sQLiteStatementPrepare.getLong(0) : 0L);
            sQLiteStatementPrepare.close();
            return lValueOf;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> o() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.nu7
    public int a(final DBFitPlan dBFitPlan) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.qu7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.q(dBFitPlan, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.nu7
    public int b(final List<DBFitPlan> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.tu7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.r(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.nu7
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.uu7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vu7.l(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.nu7
    public long d(final DBFitPlan dBFitPlan) {
        return ((Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ru7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.p(dBFitPlan, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.nu7
    public DBFitPlan e(final String str, final String str2) {
        return (DBFitPlan) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.ou7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vu7.k(str, str2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.nu7
    public List<DBFitPlan> f(final String str, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.pu7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vu7.j(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.nu7
    public List<DBFitPlan> g(final long j, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.su7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return vu7.i(str, j, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ Long p(DBFitPlan dBFitPlan, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBFitPlan));
    }

    public final /* synthetic */ Integer q(DBFitPlan dBFitPlan, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handle(sQLiteConnection, dBFitPlan));
    }

    public final /* synthetic */ Integer r(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }
}
