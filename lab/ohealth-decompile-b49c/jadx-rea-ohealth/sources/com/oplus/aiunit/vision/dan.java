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
import com.heytap.databaseengineservice.db.table.fitness.DBThirdPartFitCourse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class dan implements v9n {
    public final RoomDatabase a;
    public final EntityInsertAdapter<DBThirdPartFitCourse> b = new a();
    public final EntityDeleteOrUpdateAdapter<DBThirdPartFitCourse> c = new b();

    public class a extends EntityInsertAdapter<DBThirdPartFitCourse> {
        public a() {
        }

        @Override // androidx.room.EntityInsertAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBThirdPartFitCourse dBThirdPartFitCourse) {
            if (dBThirdPartFitCourse.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBThirdPartFitCourse.getSsoid());
            }
            if (dBThirdPartFitCourse.getCourseId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBThirdPartFitCourse.getCourseId());
            }
            sQLiteStatement.mo4745bindLong(3, dBThirdPartFitCourse.getCourseSource());
            if (dBThirdPartFitCourse.getCourseName() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBThirdPartFitCourse.getCourseName());
            }
            if (dBThirdPartFitCourse.getCourseDetail() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBThirdPartFitCourse.getCourseDetail());
            }
            sQLiteStatement.mo4745bindLong(6, dBThirdPartFitCourse.getTotalDuration());
            sQLiteStatement.mo4745bindLong(7, dBThirdPartFitCourse.getTotalCalorie());
            sQLiteStatement.mo4745bindLong(8, dBThirdPartFitCourse.getDeleted());
            sQLiteStatement.mo4745bindLong(9, dBThirdPartFitCourse.getDeletedTimestamp());
            sQLiteStatement.mo4745bindLong(10, dBThirdPartFitCourse.getLastTrainTime());
            sQLiteStatement.mo4745bindLong(11, dBThirdPartFitCourse.getFinishNumber());
            sQLiteStatement.mo4745bindLong(12, dBThirdPartFitCourse.getSportMode());
            sQLiteStatement.mo4745bindLong(13, dBThirdPartFitCourse.getDifficultyLevel());
            sQLiteStatement.mo4745bindLong(14, dBThirdPartFitCourse.getTheoryCalorie());
            sQLiteStatement.mo4745bindLong(15, dBThirdPartFitCourse.getTheoryDuration());
            if (dBThirdPartFitCourse.getImageUrlThumb() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBThirdPartFitCourse.getImageUrlThumb());
            }
            if (dBThirdPartFitCourse.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBThirdPartFitCourse.getExtension());
            }
            sQLiteStatement.mo4745bindLong(18, dBThirdPartFitCourse.getJoinTime());
            sQLiteStatement.mo4745bindLong(19, dBThirdPartFitCourse.getModifiedTime());
            sQLiteStatement.mo4745bindLong(20, dBThirdPartFitCourse.getSyncStatus());
        }

        @Override // androidx.room.EntityInsertAdapter
        @NonNull
        public String createQuery() {
            return "INSERT OR REPLACE INTO `DBThirdPartFitCourse` (`ssoid`,`course_id`,`course_source`,`course_name`,`course_detail`,`total_duration`,`total_calorie`,`deleted`,`deleted_timestamp`,`last_train_time`,`finish_number`,`sport_mode`,`difficulty_level`,`theory_calorie`,`theory_duration`,`image_url_thumb`,`extension`,`join_time`,`modified_timestamp`,`sync_status`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    public class b extends EntityDeleteOrUpdateAdapter<DBThirdPartFitCourse> {
        public b() {
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(@NonNull SQLiteStatement sQLiteStatement, DBThirdPartFitCourse dBThirdPartFitCourse) {
            if (dBThirdPartFitCourse.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(1);
            } else {
                sQLiteStatement.mo4747bindText(1, dBThirdPartFitCourse.getSsoid());
            }
            if (dBThirdPartFitCourse.getCourseId() == null) {
                sQLiteStatement.mo4746bindNull(2);
            } else {
                sQLiteStatement.mo4747bindText(2, dBThirdPartFitCourse.getCourseId());
            }
            sQLiteStatement.mo4745bindLong(3, dBThirdPartFitCourse.getCourseSource());
            if (dBThirdPartFitCourse.getCourseName() == null) {
                sQLiteStatement.mo4746bindNull(4);
            } else {
                sQLiteStatement.mo4747bindText(4, dBThirdPartFitCourse.getCourseName());
            }
            if (dBThirdPartFitCourse.getCourseDetail() == null) {
                sQLiteStatement.mo4746bindNull(5);
            } else {
                sQLiteStatement.mo4747bindText(5, dBThirdPartFitCourse.getCourseDetail());
            }
            sQLiteStatement.mo4745bindLong(6, dBThirdPartFitCourse.getTotalDuration());
            sQLiteStatement.mo4745bindLong(7, dBThirdPartFitCourse.getTotalCalorie());
            sQLiteStatement.mo4745bindLong(8, dBThirdPartFitCourse.getDeleted());
            sQLiteStatement.mo4745bindLong(9, dBThirdPartFitCourse.getDeletedTimestamp());
            sQLiteStatement.mo4745bindLong(10, dBThirdPartFitCourse.getLastTrainTime());
            sQLiteStatement.mo4745bindLong(11, dBThirdPartFitCourse.getFinishNumber());
            sQLiteStatement.mo4745bindLong(12, dBThirdPartFitCourse.getSportMode());
            sQLiteStatement.mo4745bindLong(13, dBThirdPartFitCourse.getDifficultyLevel());
            sQLiteStatement.mo4745bindLong(14, dBThirdPartFitCourse.getTheoryCalorie());
            sQLiteStatement.mo4745bindLong(15, dBThirdPartFitCourse.getTheoryDuration());
            if (dBThirdPartFitCourse.getImageUrlThumb() == null) {
                sQLiteStatement.mo4746bindNull(16);
            } else {
                sQLiteStatement.mo4747bindText(16, dBThirdPartFitCourse.getImageUrlThumb());
            }
            if (dBThirdPartFitCourse.getExtension() == null) {
                sQLiteStatement.mo4746bindNull(17);
            } else {
                sQLiteStatement.mo4747bindText(17, dBThirdPartFitCourse.getExtension());
            }
            sQLiteStatement.mo4745bindLong(18, dBThirdPartFitCourse.getJoinTime());
            sQLiteStatement.mo4745bindLong(19, dBThirdPartFitCourse.getModifiedTime());
            sQLiteStatement.mo4745bindLong(20, dBThirdPartFitCourse.getSyncStatus());
            if (dBThirdPartFitCourse.getSsoid() == null) {
                sQLiteStatement.mo4746bindNull(21);
            } else {
                sQLiteStatement.mo4747bindText(21, dBThirdPartFitCourse.getSsoid());
            }
            if (dBThirdPartFitCourse.getCourseId() == null) {
                sQLiteStatement.mo4746bindNull(22);
            } else {
                sQLiteStatement.mo4747bindText(22, dBThirdPartFitCourse.getCourseId());
            }
        }

        @Override // androidx.room.EntityDeleteOrUpdateAdapter
        @NonNull
        public String createQuery() {
            return "UPDATE OR ABORT `DBThirdPartFitCourse` SET `ssoid` = ?,`course_id` = ?,`course_source` = ?,`course_name` = ?,`course_detail` = ?,`total_duration` = ?,`total_calorie` = ?,`deleted` = ?,`deleted_timestamp` = ?,`last_train_time` = ?,`finish_number` = ?,`sport_mode` = ?,`difficulty_level` = ?,`theory_calorie` = ?,`theory_duration` = ?,`image_url_thumb` = ?,`extension` = ?,`join_time` = ?,`modified_timestamp` = ?,`sync_status` = ? WHERE `ssoid` = ? AND `course_id` = ?";
        }
    }

    public dan(@NonNull RoomDatabase roomDatabase) {
        this.a = roomDatabase;
    }

    public static /* synthetic */ List j(String str, int i, SQLiteConnection sQLiteConnection) {
        int i2;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBThirdPartFitCourse where ssoid = ? and sport_mode = ? and deleted != 1");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            sQLiteStatementPrepare.mo4745bindLong(2, i);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "course_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBThirdPartFitCourseTable.COURSE_SOURCE);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "course_name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "course_detail");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_calorie");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBThirdPartFitCourseTable.DELETED_TIMESTAMP);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_train_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "finish_number");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "difficulty_level");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "theory_calorie");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "theory_duration");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "image_url_thumb");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "join_time");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBThirdPartFitCourse dBThirdPartFitCourse = new DBThirdPartFitCourse();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i2 = columnIndexOrThrow;
                    text = null;
                } else {
                    i2 = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBThirdPartFitCourse.setSsoid(text);
                dBThirdPartFitCourse.setCourseId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                int i3 = columnIndexOrThrow13;
                int i4 = columnIndexOrThrow14;
                dBThirdPartFitCourse.setCourseSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBThirdPartFitCourse.setCourseName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBThirdPartFitCourse.setCourseDetail(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBThirdPartFitCourse.setTotalDuration((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBThirdPartFitCourse.setTotalCalorie((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBThirdPartFitCourse.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBThirdPartFitCourse.setDeletedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBThirdPartFitCourse.setLastTrainTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBThirdPartFitCourse.setFinishNumber((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBThirdPartFitCourse.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBThirdPartFitCourse.setDifficultyLevel((int) sQLiteStatementPrepare.getLong(i3));
                int i5 = columnIndexOrThrow2;
                int i6 = columnIndexOrThrow3;
                dBThirdPartFitCourse.setTheoryCalorie((int) sQLiteStatementPrepare.getLong(i4));
                int i7 = columnIndexOrThrow15;
                int i8 = columnIndexOrThrow4;
                dBThirdPartFitCourse.setTheoryDuration((int) sQLiteStatementPrepare.getLong(i7));
                int i9 = columnIndexOrThrow16;
                dBThirdPartFitCourse.setImageUrlThumb(sQLiteStatementPrepare.isNull(i9) ? null : sQLiteStatementPrepare.getText(i9));
                int i10 = columnIndexOrThrow17;
                dBThirdPartFitCourse.setExtension(sQLiteStatementPrepare.isNull(i10) ? null : sQLiteStatementPrepare.getText(i10));
                columnIndexOrThrow16 = i9;
                int i11 = columnIndexOrThrow18;
                dBThirdPartFitCourse.setJoinTime(sQLiteStatementPrepare.getLong(i11));
                columnIndexOrThrow17 = i10;
                int i12 = columnIndexOrThrow19;
                dBThirdPartFitCourse.setModifiedTime(sQLiteStatementPrepare.getLong(i12));
                int i13 = columnIndexOrThrow5;
                int i14 = columnIndexOrThrow20;
                dBThirdPartFitCourse.setSyncStatus((int) sQLiteStatementPrepare.getLong(i14));
                arrayList2.add(dBThirdPartFitCourse);
                columnIndexOrThrow20 = i14;
                arrayList = arrayList2;
                columnIndexOrThrow5 = i13;
                columnIndexOrThrow3 = i6;
                columnIndexOrThrow4 = i8;
                columnIndexOrThrow19 = i12;
                columnIndexOrThrow2 = i5;
                columnIndexOrThrow15 = i7;
                columnIndexOrThrow18 = i11;
                columnIndexOrThrow14 = i4;
                columnIndexOrThrow = i2;
                columnIndexOrThrow13 = i3;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ List k(String str, SQLiteConnection sQLiteConnection) {
        int i;
        String text;
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBThirdPartFitCourse where ssoid = ? and sync_status = 0");
        try {
            if (str == null) {
                sQLiteStatementPrepare.mo4746bindNull(1);
            } else {
                sQLiteStatementPrepare.mo4747bindText(1, str);
            }
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "course_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBThirdPartFitCourseTable.COURSE_SOURCE);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "course_name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "course_detail");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_calorie");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBThirdPartFitCourseTable.DELETED_TIMESTAMP);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_train_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "finish_number");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "difficulty_level");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "theory_calorie");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "theory_duration");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "image_url_thumb");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "join_time");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                ArrayList arrayList2 = arrayList;
                DBThirdPartFitCourse dBThirdPartFitCourse = new DBThirdPartFitCourse();
                if (sQLiteStatementPrepare.isNull(columnIndexOrThrow)) {
                    i = columnIndexOrThrow;
                    text = null;
                } else {
                    i = columnIndexOrThrow;
                    text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                }
                dBThirdPartFitCourse.setSsoid(text);
                dBThirdPartFitCourse.setCourseId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                int i2 = columnIndexOrThrow13;
                int i3 = columnIndexOrThrow14;
                dBThirdPartFitCourse.setCourseSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBThirdPartFitCourse.setCourseName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBThirdPartFitCourse.setCourseDetail(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBThirdPartFitCourse.setTotalDuration((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBThirdPartFitCourse.setTotalCalorie((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBThirdPartFitCourse.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBThirdPartFitCourse.setDeletedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBThirdPartFitCourse.setLastTrainTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBThirdPartFitCourse.setFinishNumber((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBThirdPartFitCourse.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBThirdPartFitCourse.setDifficultyLevel((int) sQLiteStatementPrepare.getLong(i2));
                int i4 = columnIndexOrThrow2;
                int i5 = columnIndexOrThrow3;
                dBThirdPartFitCourse.setTheoryCalorie((int) sQLiteStatementPrepare.getLong(i3));
                int i6 = columnIndexOrThrow15;
                int i7 = columnIndexOrThrow4;
                dBThirdPartFitCourse.setTheoryDuration((int) sQLiteStatementPrepare.getLong(i6));
                int i8 = columnIndexOrThrow16;
                dBThirdPartFitCourse.setImageUrlThumb(sQLiteStatementPrepare.isNull(i8) ? null : sQLiteStatementPrepare.getText(i8));
                int i9 = columnIndexOrThrow17;
                dBThirdPartFitCourse.setExtension(sQLiteStatementPrepare.isNull(i9) ? null : sQLiteStatementPrepare.getText(i9));
                columnIndexOrThrow16 = i8;
                int i10 = columnIndexOrThrow18;
                dBThirdPartFitCourse.setJoinTime(sQLiteStatementPrepare.getLong(i10));
                int i11 = columnIndexOrThrow19;
                dBThirdPartFitCourse.setModifiedTime(sQLiteStatementPrepare.getLong(i11));
                int i12 = columnIndexOrThrow20;
                int i13 = columnIndexOrThrow5;
                dBThirdPartFitCourse.setSyncStatus((int) sQLiteStatementPrepare.getLong(i12));
                arrayList2.add(dBThirdPartFitCourse);
                columnIndexOrThrow19 = i11;
                columnIndexOrThrow2 = i4;
                columnIndexOrThrow14 = i3;
                columnIndexOrThrow13 = i2;
                columnIndexOrThrow17 = i9;
                arrayList = arrayList2;
                columnIndexOrThrow5 = i13;
                columnIndexOrThrow4 = i7;
                columnIndexOrThrow20 = i12;
                columnIndexOrThrow15 = i6;
                columnIndexOrThrow3 = i5;
                columnIndexOrThrow18 = i10;
                columnIndexOrThrow = i;
            }
            ArrayList arrayList3 = arrayList;
            sQLiteStatementPrepare.close();
            return arrayList3;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    public static /* synthetic */ Long m(String str, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select MAX(modified_timestamp) from DBThirdPartFitCourse where ssoid = ?");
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

    public static /* synthetic */ DBThirdPartFitCourse n(String str, String str2, SQLiteConnection sQLiteConnection) {
        SQLiteStatement sQLiteStatementPrepare = sQLiteConnection.prepare("select * from DBThirdPartFitCourse where ssoid = ? and course_id = ?");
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
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "ssoid");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "course_id");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBThirdPartFitCourseTable.COURSE_SOURCE);
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "course_name");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "course_detail");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_duration");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "total_calorie");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "deleted");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, DBTableConstants.DBThirdPartFitCourseTable.DELETED_TIMESTAMP);
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "last_train_time");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "finish_number");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sport_mode");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "difficulty_level");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "theory_calorie");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "theory_duration");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "image_url_thumb");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "extension");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "join_time");
            int columnIndexOrThrow19 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "modified_timestamp");
            int columnIndexOrThrow20 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "sync_status");
            DBThirdPartFitCourse dBThirdPartFitCourse = null;
            if (sQLiteStatementPrepare.step()) {
                DBThirdPartFitCourse dBThirdPartFitCourse2 = new DBThirdPartFitCourse();
                dBThirdPartFitCourse2.setSsoid(sQLiteStatementPrepare.isNull(columnIndexOrThrow) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow));
                dBThirdPartFitCourse2.setCourseId(sQLiteStatementPrepare.isNull(columnIndexOrThrow2) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow2));
                dBThirdPartFitCourse2.setCourseSource((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow3));
                dBThirdPartFitCourse2.setCourseName(sQLiteStatementPrepare.isNull(columnIndexOrThrow4) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow4));
                dBThirdPartFitCourse2.setCourseDetail(sQLiteStatementPrepare.isNull(columnIndexOrThrow5) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow5));
                dBThirdPartFitCourse2.setTotalDuration((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow6));
                dBThirdPartFitCourse2.setTotalCalorie((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow7));
                dBThirdPartFitCourse2.setDeleted((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow8));
                dBThirdPartFitCourse2.setDeletedTimestamp(sQLiteStatementPrepare.getLong(columnIndexOrThrow9));
                dBThirdPartFitCourse2.setLastTrainTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow10));
                dBThirdPartFitCourse2.setFinishNumber((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow11));
                dBThirdPartFitCourse2.setSportMode((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow12));
                dBThirdPartFitCourse2.setDifficultyLevel((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow13));
                dBThirdPartFitCourse2.setTheoryCalorie((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow14));
                dBThirdPartFitCourse2.setTheoryDuration((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow15));
                dBThirdPartFitCourse2.setImageUrlThumb(sQLiteStatementPrepare.isNull(columnIndexOrThrow16) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow16));
                dBThirdPartFitCourse2.setExtension(sQLiteStatementPrepare.isNull(columnIndexOrThrow17) ? null : sQLiteStatementPrepare.getText(columnIndexOrThrow17));
                dBThirdPartFitCourse2.setJoinTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow18));
                dBThirdPartFitCourse2.setModifiedTime(sQLiteStatementPrepare.getLong(columnIndexOrThrow19));
                dBThirdPartFitCourse2.setSyncStatus((int) sQLiteStatementPrepare.getLong(columnIndexOrThrow20));
                dBThirdPartFitCourse = dBThirdPartFitCourse2;
            }
            sQLiteStatementPrepare.close();
            return dBThirdPartFitCourse;
        } catch (Throwable th) {
            sQLiteStatementPrepare.close();
            throw th;
        }
    }

    @NonNull
    public static List<Class<?>> o() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.oplus.aiunit.vision.v9n
    public int a(final DBThirdPartFitCourse dBThirdPartFitCourse) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.z9n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.q(dBThirdPartFitCourse, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.v9n
    public int b(final List<DBThirdPartFitCourse> list) {
        return ((Integer) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.ban
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.r(list, (SQLiteConnection) obj);
            }
        })).intValue();
    }

    @Override // com.oplus.aiunit.vision.v9n
    public long c(final String str) {
        return ((Long) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.can
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return dan.m(str, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.v9n
    public long d(final DBThirdPartFitCourse dBThirdPartFitCourse) {
        return ((Long) DBUtil.performBlocking(this.a, false, true, new Function1() { // from class: com.oplus.aiunit.vision.y9n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.i.p(dBThirdPartFitCourse, (SQLiteConnection) obj);
            }
        })).longValue();
    }

    @Override // com.oplus.aiunit.vision.v9n
    public DBThirdPartFitCourse e(final String str, final String str2) {
        return (DBThirdPartFitCourse) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.w9n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return dan.n(str, str2, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.v9n
    public List<DBThirdPartFitCourse> f(final String str, final int i) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.x9n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return dan.j(str, i, (SQLiteConnection) obj);
            }
        });
    }

    @Override // com.oplus.aiunit.vision.v9n
    public List<DBThirdPartFitCourse> h(final String str) {
        return (List) DBUtil.performBlocking(this.a, true, false, new Function1() { // from class: com.oplus.aiunit.vision.aan
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return dan.k(str, (SQLiteConnection) obj);
            }
        });
    }

    public final /* synthetic */ Long p(DBThirdPartFitCourse dBThirdPartFitCourse, SQLiteConnection sQLiteConnection) {
        return Long.valueOf(this.b.insertAndReturnId(sQLiteConnection, dBThirdPartFitCourse));
    }

    public final /* synthetic */ Integer q(DBThirdPartFitCourse dBThirdPartFitCourse, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handle(sQLiteConnection, dBThirdPartFitCourse));
    }

    public final /* synthetic */ Integer r(List list, SQLiteConnection sQLiteConnection) {
        return Integer.valueOf(this.c.handleMultiple(sQLiteConnection, list));
    }
}
