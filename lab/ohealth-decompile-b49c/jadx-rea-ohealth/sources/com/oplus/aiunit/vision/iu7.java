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
import com.heytap.databaseengineservice.db.table.fitness.DBFitCourse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class iu7 implements au7 {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBFitCourse> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBFitCourse> c = new b();

    public class a extends EntityInsertAdapter<DBFitCourse> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBFitCourse dBFitCourse) {
            sQLiteStatement.mo4745bindLong(1, dBFitCourse.getId());
            if (dBFitCourse.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBFitCourse.getSsoid());
            }
            if (dBFitCourse.getCourseId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBFitCourse.getCourseId());
            }
            if (dBFitCourse.getCourseName() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBFitCourse.getCourseName());
            }
            if (dBFitCourse.getCourseDetail() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBFitCourse.getCourseDetail());
            }
            sQLiteStatement.mo4745bindLong(6, dBFitCourse.getLastTrainTime());
            sQLiteStatement.mo4745bindLong(7, dBFitCourse.getType());
            sQLiteStatement.mo4745bindLong(8, dBFitCourse.getFinishNumber());
            sQLiteStatement.mo4745bindLong(9, dBFitCourse.getNumber());
            sQLiteStatement.mo4745bindLong(10, dBFitCourse.getTrainType());
            sQLiteStatement.mo4745bindLong(11, dBFitCourse.getTotalCalorie());
            sQLiteStatement.mo4745bindLong(12, dBFitCourse.getDifficultyLevel());
            sQLiteStatement.mo4745bindLong(13, dBFitCourse.getTheoryCalorie());
            sQLiteStatement.mo4745bindLong(14, dBFitCourse.getTotalDuration());
            sQLiteStatement.mo4745bindLong(15, dBFitCourse.getTheoryDuration());
            if (dBFitCourse.getImageUrlShare() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBFitCourse.getImageUrlShare());
            }
            if (dBFitCourse.getImageUrlThumb() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBFitCourse.getImageUrlThumb());
            }
            if (dBFitCourse.getImageUrlRecord() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBFitCourse.getImageUrlRecord());
            }
            sQLiteStatement.mo4745bindLong(19, dBFitCourse.getJoinTime());
            sQLiteStatement.mo4745bindLong(20, dBFitCourse.getModifiedTime());
            sQLiteStatement.mo4745bindLong(21, dBFitCourse.getSyncStatus());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBFitCourse` (`_id`,`ssoid`,`course_id`,`course_name`,`course_detail`,`last_train_time`,`type`,`finish_number`,`number`,`train_type`,`total_calorie`,`difficulty_level`,`theory_calorie`,`total_duration`,`theory_duration`,`image_url_share`,`image_url_thumb`,`image_url_record`,`join_time`,`modified_time`,`sync_status`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBFitCourse> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBFitCourse dBFitCourse) {
            sQLiteStatement.mo4745bindLong(1, dBFitCourse.getId());
            if (dBFitCourse.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBFitCourse.getSsoid());
            }
            if (dBFitCourse.getCourseId() == null) {
                sQLiteStatement.mo4746bindNull(3);
            } else {
                sQLiteStatement.mo4747bindText(3, dBFitCourse.getCourseId());
            }
            if (dBFitCourse.getCourseName() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBFitCourse.getCourseName());
            }
            if (dBFitCourse.getCourseDetail() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBFitCourse.getCourseDetail());
            }
            sQLiteStatement.mo4745bindLong(6, dBFitCourse.getLastTrainTime());
            sQLiteStatement.mo4745bindLong(7, dBFitCourse.getType());
            sQLiteStatement.mo4745bindLong(8, dBFitCourse.getFinishNumber());
            sQLiteStatement.mo4745bindLong(9, dBFitCourse.getNumber());
            sQLiteStatement.mo4745bindLong(10, dBFitCourse.getTrainType());
            sQLiteStatement.mo4745bindLong(11, dBFitCourse.getTotalCalorie());
            sQLiteStatement.mo4745bindLong(12, dBFitCourse.getDifficultyLevel());
            sQLiteStatement.mo4745bindLong(13, dBFitCourse.getTheoryCalorie());
            sQLiteStatement.mo4745bindLong(14, dBFitCourse.getTotalDuration());
            sQLiteStatement.mo4745bindLong(15, dBFitCourse.getTheoryDuration());
            if (dBFitCourse.getImageUrlShare() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBFitCourse.getImageUrlShare());
            }
            if (dBFitCourse.getImageUrlThumb() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBFitCourse.getImageUrlThumb());
            }
            if (dBFitCourse.getImageUrlRecord() == null) {
                sQLiteStatement.mo4746bindNull(18);
            } else {
                sQLiteStatement.mo4747bindText(18, dBFitCourse.getImageUrlRecord());
            }
            sQLiteStatement.mo4745bindLong(19, dBFitCourse.getJoinTime());
            sQLiteStatement.mo4745bindLong(20, dBFitCourse.getModifiedTime());
            sQLiteStatement.mo4745bindLong(21, dBFitCourse.getSyncStatus());
            sQLiteStatement.mo4745bindLong(22, dBFitCourse.getId());
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBFitCourse` SET `_id` = ?,`ssoid` = ?,`course_id` = ?,`course_name` = ?,`course_detail` = ?,`last_train_time` = ?,`type` = ?,`finish_number` = ?,`number` = ?,`train_type` = ?,`total_calorie` = ?,`difficulty_level` = ?,`theory_calorie` = ?,`total_duration` = ?,`theory_duration` = ?,`image_url_share` = ?,`image_url_thumb` = ?,`image_url_record` = ?,`join_time` = ?,`modified_time` = ?,`sync_status` = ? WHERE `_id` = ?";
        }
    }

    public iu7(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ Long a(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_time) from DBFitCourse where ssoid = ?");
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

    public static /* synthetic */ DBFitCourse k(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBFitCourse where ssoid = ? and course_id = ?");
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
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "course_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "course_name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "course_detail");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_train_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "finish_number");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "number");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_type");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_calorie");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "difficulty_level");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "theory_calorie");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "theory_duration");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitCourseTable.IMAGE_URL_SHARE);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "image_url_thumb");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitCourseTable.IMAGE_URL_RECORD);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "join_time");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            DBFitCourse dBFitCourse = null;
            if (sQLiteStatementPrepare.step()) {
                DBFitCourse dBFitCourse2 = new DBFitCourse();
                dBFitCourse2.setId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBFitCourse2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBFitCourse2.setCourseId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBFitCourse2.setCourseName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBFitCourse2.setCourseDetail(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBFitCourse2.setLastTrainTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBFitCourse2.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBFitCourse2.setFinishNumber((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBFitCourse2.setNumber((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBFitCourse2.setTrainType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBFitCourse2.setTotalCalorie((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBFitCourse2.setDifficultyLevel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBFitCourse2.setTheoryCalorie((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBFitCourse2.setTotalDuration((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                dBFitCourse2.setTheoryDuration((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow15));
                dBFitCourse2.setImageUrlShare(sQLiteStatementPrepare.isNull(columnIndexOrThrow16) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow16));
                dBFitCourse2.setImageUrlThumb(sQLiteStatementPrepare.isNull(columnIndexOrThrow17) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow17));
                dBFitCourse2.setImageUrlRecord(sQLiteStatementPrepare.isNull(columnIndexOrThrow18) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow18));
                dBFitCourse2.setJoinTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow19));
                dBFitCourse2.setModifiedTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow20));
                dBFitCourse2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow21));
                dBFitCourse = dBFitCourse2;
            }
            sQLiteStatementPrepare.close();
            return dBFitCourse;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List m(String str, long j, int i, int i2, SQLiteConnection sQLiteConnection) {
        int i3;
        String text;
        String text2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBFitCourse where ssoid = ? and sync_status = 0 and _id > ? order by case when ? = 1 then _id end desc, case when ? = 0 then _id end asc limit ?");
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
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "course_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "course_name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "course_detail");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_train_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "finish_number");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "number");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_type");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_calorie");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "difficulty_level");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "theory_calorie");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "theory_duration");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitCourseTable.IMAGE_URL_SHARE);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "image_url_thumb");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitCourseTable.IMAGE_URL_RECORD);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "join_time");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBFitCourse dBFitCourse = new DBFitCourse();
                int i4 = columnIndexOrThrow13;
                int i5 = columnIndexOrThrow14;
                dBFitCourse.setId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBFitCourse.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBFitCourse.setCourseId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBFitCourse.setCourseName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBFitCourse.setCourseDetail(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i6 = columnIndexOrThrow2;
                int i7 = columnIndexOrThrow3;
                dBFitCourse.setLastTrainTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBFitCourse.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBFitCourse.setFinishNumber((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBFitCourse.setNumber((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBFitCourse.setTrainType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBFitCourse.setTotalCalorie((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBFitCourse.setDifficultyLevel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBFitCourse.setTheoryCalorie((int) sQLiteStatementPrepare.getLong(i4));
                int i8 = columnIndexOrThrow4;
                columnIndexOrThrow14 = i5;
                int i9 = columnIndexOrThrow5;
                dBFitCourse.setTotalDuration((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i10 = columnIndexOrThrow15;
                int i11 = columnIndexOrThrow6;
                dBFitCourse.setTheoryDuration((int) sQLiteStatementPrepare.getLong(i10));
                int i12 = columnIndexOrThrow16;
                dBFitCourse.setImageUrlShare(sQLiteStatementPrepare.isNull(i12) ? null : sQLiteStatementPrepare.getText(i12));
                int i13 = columnIndexOrThrow17;
                if (sQLiteStatementPrepare.isNull(i13)) {
                    i3 = columnIndexOrThrow;
                    text = null;
                } else {
                    i3 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(i13);
                }
                dBFitCourse.setImageUrlThumb(text);
                int i14 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i14)) {
                    columnIndexOrThrow18 = i14;
                    text2 = null;
                } else {
                    columnIndexOrThrow18 = i14;
                    text2 = sQLiteStatementPrepare.getText(i14);
                }
                dBFitCourse.setImageUrlRecord(text2);
                int i15 = columnIndexOrThrow19;
                dBFitCourse.setJoinTime(sQLiteStatementPrepare.getLong(i15));
                int i16 = columnIndexOrThrow20;
                columnIndexOrThrow17 = i13;
                dBFitCourse.setModifiedTime(sQLiteStatementPrepare.getLong(i16));
                int i17 = columnIndexOrThrow7;
                int i18 = columnIndexOrThrow21;
                dBFitCourse.setSyncStatus((int) sQLiteStatementPrepare.getLong(i18));
                arrayList2.add(dBFitCourse);
                columnIndexOrThrow13 = i4;
                columnIndexOrThrow2 = i6;
                columnIndexOrThrow7 = i17;
                columnIndexOrThrow19 = i15;
                columnIndexOrThrow20 = i16;
                columnIndexOrThrow21 = i18;
                columnIndexOrThrow4 = i8;
                columnIndexOrThrow5 = i9;
                columnIndexOrThrow3 = i7;
                columnIndexOrThrow = i3;
                arrayList = arrayList2;
                columnIndexOrThrow16 = i12;
                columnIndexOrThrow6 = i11;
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

    public static /* synthetic */ List n(String str, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        String text;
        int i3;
        String text2;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBFitCourse where ssoid = ? and train_type = ?");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "_id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "course_id");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "course_name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "course_detail");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_train_time");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "type");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "finish_number");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "number");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "train_type");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_calorie");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "difficulty_level");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "theory_calorie");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "theory_duration");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitCourseTable.IMAGE_URL_SHARE);
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "image_url_thumb");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBFitCourseTable.IMAGE_URL_RECORD);
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "join_time");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_time");
            int columnIndexOrThrow21 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBFitCourse dBFitCourse = new DBFitCourse();
                int i4 = columnIndexOrThrow13;
                int i5 = columnIndexOrThrow14;
                dBFitCourse.setId(sQLiteStatementPrepare.getLong(columnIndexOrThrow));
                dBFitCourse.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBFitCourse.setCourseId(sQLiteStatementPrepare.isNull(columnIndexOrThrow3) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow3));
                dBFitCourse.setCourseName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBFitCourse.setCourseDetail(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                int i6 = columnIndexOrThrow2;
                int i7 = columnIndexOrThrow3;
                dBFitCourse.setLastTrainTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBFitCourse.setType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBFitCourse.setFinishNumber((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBFitCourse.setNumber((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBFitCourse.setTrainType((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBFitCourse.setTotalCalorie((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBFitCourse.setDifficultyLevel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBFitCourse.setTheoryCalorie((int) sQLiteStatementPrepare.getLong(i4));
                int i8 = columnIndexOrThrow4;
                columnIndexOrThrow14 = i5;
                int i9 = columnIndexOrThrow5;
                dBFitCourse.setTotalDuration((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                int i10 = columnIndexOrThrow15;
                int i11 = columnIndexOrThrow6;
                dBFitCourse.setTheoryDuration((int) sQLiteStatementPrepare.getLong(i10));
                int i12 = columnIndexOrThrow16;
                dBFitCourse.setImageUrlShare(sQLiteStatementPrepare.isNull(i12) ? null : sQLiteStatementPrepare.getText(i12));
                int i13 = columnIndexOrThrow17;
                if (sQLiteStatementPrepare.isNull(i13)) {
                    i2 = columnIndexOrThrow;
                    text = null;
                } else {
                    i2 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(i13);
                }
                dBFitCourse.setImageUrlThumb(text);
                int i14 = columnIndexOrThrow18;
                if (sQLiteStatementPrepare.isNull(i14)) {
                    i3 = i14;
                    text2 = null;
                } else {
                    i3 = i14;
                    text2 = sQLiteStatementPrepare.getText(i14);
                }
                dBFitCourse.setImageUrlRecord(text2);
                int i15 = columnIndexOrThrow19;
                dBFitCourse.setJoinTime(sQLiteStatementPrepare.getLong(i15));
                columnIndexOrThrow17 = i13;
                int i16 = columnIndexOrThrow20;
                dBFitCourse.setModifiedTime(sQLiteStatementPrepare.getLong(i16));
                int i17 = columnIndexOrThrow7;
                int i18 = columnIndexOrThrow21;
                dBFitCourse.setSyncStatus((int) sQLiteStatementPrepare.getLong(i18));
                arrayList2.add(dBFitCourse);
                columnIndexOrThrow = i2;
                columnIndexOrThrow16 = i12;
                columnIndexOrThrow19 = i15;
                columnIndexOrThrow13 = i4;
                columnIndexOrThrow2 = i6;
                columnIndexOrThrow21 = i18;
                columnIndexOrThrow7 = i17;
                columnIndexOrThrow5 = i9;
                columnIndexOrThrow3 = i7;
                columnIndexOrThrow20 = i16;
                columnIndexOrThrow4 = i8;
                arrayList = arrayList2;
                columnIndexOrThrow6 = i11;
                columnIndexOrThrow15 = i10;
                columnIndexOrThrow18 = i3;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> o() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.au7
    public int b(final List<DBFitCourse> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.hu7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.r(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.au7
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.gu7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return iu7.a(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.au7
    public DBFitCourse e(final String str, final String str2) {
        return (DBFitCourse) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.bu7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return iu7.k(str, str2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.au7
    public List<DBFitCourse> f(final String str, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.cu7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return iu7.n(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.au7
    public List<DBFitCourse> g(final long j, final int i, final int i2, final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.fu7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return iu7.m(str, j, i2, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.au7
    public int h(final DBFitCourse dBFitCourse) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.eu7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.q(dBFitCourse, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.au7
    public long i(final DBFitCourse dBFitCourse) {
        return ((Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.du7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.p(dBFitCourse, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    public final /* synthetic */ Long p(DBFitCourse dBFitCourse, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBFitCourse));
    }

    public final /* synthetic */ Integer q(DBFitCourse dBFitCourse, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handle(sQLiteConnection, dBFitCourse));
    }

    public final /* synthetic */ Integer r(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }
}
