package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.RunExtra;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.base.encrypt.AesGcmAndroidKeyStore;
import com.oplus.aiunit.vision.qq9;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.zetetic.database.sqlcipher.SQLiteConnection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b(\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u000f\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J'\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010 J'\u0010\"\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J-\u0010%\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0$H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010'\u001a\u00020\rH\u0016¢\u0006\u0004\b(\u0010)J'\u0010*\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010'\u001a\u00020\rH\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u0015H\u0016¢\u0006\u0004\b,\u0010-J'\u0010.\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u0015H\u0016¢\u0006\u0004\b.\u0010/J'\u00100\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010'\u001a\u00020!H\u0016¢\u0006\u0004\b0\u00101J3\u00102\u001a\b\u0012\u0004\u0012\u00020\b0$2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\b0$H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\b4\u00105J'\u00106\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\b2\u0006\u00108\u001a\u00020\bH\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\bH\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\bH\u0016¢\u0006\u0004\b=\u0010<J\u000f\u0010>\u001a\u00020\bH\u0016¢\u0006\u0004\b>\u0010<J\u000f\u0010?\u001a\u00020\bH\u0016¢\u0006\u0004\b?\u0010<J\u000f\u0010@\u001a\u00020\bH\u0016¢\u0006\u0004\b@\u0010<J\u000f\u0010A\u001a\u00020\bH\u0016¢\u0006\u0004\bA\u0010<J\u000f\u0010B\u001a\u00020\bH\u0016¢\u0006\u0004\bB\u0010<J\u000f\u0010C\u001a\u00020\bH\u0016¢\u0006\u0004\bC\u0010<J\u000f\u0010D\u001a\u00020\bH\u0016¢\u0006\u0004\bD\u0010<J\u000f\u0010E\u001a\u00020\rH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\rH\u0016¢\u0006\u0004\bG\u0010FJ\u000f\u0010H\u001a\u00020\bH\u0016¢\u0006\u0004\bH\u0010<J\u000f\u0010I\u001a\u00020\bH\u0016¢\u0006\u0004\bI\u0010<J\u000f\u0010J\u001a\u00020\bH\u0016¢\u0006\u0004\bJ\u0010<J\u000f\u0010K\u001a\u00020\bH\u0016¢\u0006\u0004\bK\u0010<J\u000f\u0010L\u001a\u00020\bH\u0016¢\u0006\u0004\bL\u0010<J'\u0010Q\u001a\u00020M2\u0006\u0010N\u001a\u00020M2\u0006\u0010O\u001a\u00020\r2\u0006\u0010P\u001a\u00020MH\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\bH\u0016¢\u0006\u0004\bS\u0010<J\u000f\u0010T\u001a\u00020\rH\u0016¢\u0006\u0004\bT\u0010FJ5\u0010X\u001a\u00020\b2\u0006\u0010O\u001a\u00020\r2\b\u0010U\u001a\u0004\u0018\u00010\b2\b\u0010V\u001a\u0004\u0018\u00010\b2\b\u0010W\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u00020\b2\u0006\u00108\u001a\u00020\bH\u0016¢\u0006\u0004\bZ\u0010:J\u0017\u0010\\\u001a\u00020\b2\u0006\u00109\u001a\u00020[H\u0016¢\u0006\u0004\b\\\u0010]J#\u0010^\u001a\u00028\u0000\"\u0004\b\u0000\u0010^2\f\u0010`\u001a\b\u0012\u0004\u0012\u00028\u00000_H\u0016¢\u0006\u0004\b^\u0010aJ#\u0010b\u001a\u00028\u0000\"\u0004\b\u0000\u0010^2\f\u0010`\u001a\b\u0012\u0004\u0012\u00028\u00000_H\u0016¢\u0006\u0004\bb\u0010aJ\u001d\u0010e\u001a\u00020\u00122\f\u0010d\u001a\b\u0012\u0004\u0012\u00020\r0cH\u0016¢\u0006\u0004\be\u0010fJ\u001d\u0010g\u001a\u00020\u00122\f\u0010d\u001a\b\u0012\u0004\u0012\u00020\r0cH\u0016¢\u0006\u0004\bg\u0010fJ\u001d\u0010h\u001a\u00020\u00122\f\u0010d\u001a\b\u0012\u0004\u0012\u00020\r0cH\u0016¢\u0006\u0004\bh\u0010fJ\u001d\u0010i\u001a\u00020\u00122\f\u0010d\u001a\b\u0012\u0004\u0012\u00020\r0cH\u0016¢\u0006\u0004\bi\u0010fJ\u000f\u0010j\u001a\u00020\bH\u0016¢\u0006\u0004\bj\u0010<J\u0019\u0010m\u001a\u0004\u0018\u00010\b2\u0006\u0010l\u001a\u00020kH\u0016¢\u0006\u0004\bm\u0010nJ\u0019\u0010p\u001a\u0004\u0018\u00010k2\u0006\u0010o\u001a\u00020\bH\u0016¢\u0006\u0004\bp\u0010qJ#\u0010r\u001a\u00028\u0000\"\u0004\b\u0000\u0010^2\f\u0010`\u001a\b\u0012\u0004\u0012\u00028\u00000_H\u0016¢\u0006\u0004\br\u0010aJ#\u0010s\u001a\u00028\u0000\"\u0004\b\u0000\u0010^2\f\u0010`\u001a\b\u0012\u0004\u0012\u00028\u00000_H\u0016¢\u0006\u0004\bs\u0010aJ)\u0010t\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\bt\u0010uJ\u0011\u0010v\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\bv\u0010<J)\u0010w\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\bw\u0010uJ1\u0010{\u001a\u0004\u0018\u00010\b2\u0006\u0010x\u001a\u00020\b2\u0006\u0010y\u001a\u00020\b2\u0006\u0010z\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b{\u0010|J\u000f\u0010}\u001a\u00020\bH\u0016¢\u0006\u0004\b}\u0010<J\u000f\u0010~\u001a\u00020\u0012H\u0016¢\u0006\u0004\b~\u0010\u0007J\u0010\u0010\u007f\u001a\u00020!H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001b\u0010\u0082\u0001\u001a\u00020\u00122\u0007\u0010\u0081\u0001\u001a\u00020!H\u0016¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001b\u0010\u0084\u0001\u001a\u00020\u00122\u0007\u0010\u0081\u0001\u001a\u00020!H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0083\u0001J\u001c\u0010\u0087\u0001\u001a\u00020\u00122\b\u0010\u0086\u0001\u001a\u00030\u0085\u0001H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u0011\u0010\u0089\u0001\u001a\u00020\u0012H\u0016¢\u0006\u0005\b\u0089\u0001\u0010\u0007J\u001c\u0010\u008c\u0001\u001a\u00020\b2\b\u0010\u008b\u0001\u001a\u00030\u008a\u0001H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J5\u0010\u0090\u0001\u001a\u00020\u00122\b\u0010\u0086\u0001\u001a\u00030\u008e\u00012\b\u0010\u008b\u0001\u001a\u00030\u008a\u00012\r\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\b0cH\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001¨\u0006\u0092\u0001"}, d2 = {"Lcom/oplus/aiunit/vision/vz4;", "Lcom/oplus/aiunit/vision/qq9$c;", "Lcom/oplus/aiunit/vision/qq9$b;", "Lcom/oplus/aiunit/vision/qq9;", "Lcom/oplus/aiunit/vision/qq9$d;", "Lcom/oplus/aiunit/vision/qq9$a;", "<init>", "()V", "", "TAG", "userId", "key", "originKey", "", "encryptMode", "i0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;", "value", "", "r", "(Ljava/lang/String;I)V", "", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;J)V", "put", "(Ljava/lang/String;Ljava/lang/String;)V", "spName", "L", "(Ljava/lang/String;Ljava/lang/String;I)V", "K", "(Ljava/lang/String;Ljava/lang/String;J)V", TtmlNode.TAG_P, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "M", "(Ljava/lang/String;Ljava/lang/String;Z)V", "", "h0", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V", "defaultValue", "getInt", "(Ljava/lang/String;I)I", ExifInterface.LONGITUDE_WEST, "(Ljava/lang/String;Ljava/lang/String;I)I", "getLong", "(Ljava/lang/String;J)J", "R", "(Ljava/lang/String;Ljava/lang/String;J)J", "d0", "(Ljava/lang/String;Ljava/lang/String;Z)Z", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;)V", "J", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", TypedValues.Custom.S_STRING, "e", "(Ljava/lang/String;)Ljava/lang/String;", "I", "()Ljava/lang/String;", "j", "C", "g0", "c", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "w", "S", "g", "()I", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "t", "v", "e0", CmcdData.STREAMING_FORMAT_HLS, CmcdData.STREAM_TYPE_LIVE, "", "dis", "sportMode", "floors", "u", "(DID)D", "c0", "z", "sportName", "runExtra", "deviceCategory", ExifInterface.LONGITUDE_EAST, "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "n", "", "X", "(Ljava/lang/Throwable;)Ljava/lang/String;", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", "tClass", "(Ljava/lang/Class;)Ljava/lang/Object;", "o", "", "requestDelayId", "Q", "([Ljava/lang/Integer;)V", "k", "G", "b", "Z", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", UserInfo.SEX_FEMALE, "(Lcom/heytap/databaseengine/model/OneTimeSport;)Ljava/lang/String;", "filePath", "N", "(Ljava/lang/String;)Lcom/heytap/databaseengine/model/OneTimeSport;", "H", "Y", "y", "(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;", "x", "P", DataCollection.CONTENT, "pw", "iv", "U", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;", "D", "a0", "f0", "()Z", CityBean.FLAG, "q", "(Z)V", "f", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db", UserInfo.SEX_OTHER, "(Landroidx/sqlite/db/SupportSQLiteDatabase;)V", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Landroid/content/Context;", "context", "b0", "(Landroid/content/Context;)Ljava/lang/String;", "Lnet/zetetic/database/sqlcipher/SQLiteConnection;", "dbKey", "B", "(Lnet/zetetic/database/sqlcipher/SQLiteConnection;Landroid/content/Context;[Ljava/lang/String;)V", "depend_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class vz4 implements qq9.c, qq9.b, qq9, qq9.d, qq9.a {
    @Override // com.oplus.aiunit.vision.qq9.c
    public int A() {
        return 65536;
    }

    @Override // com.oplus.aiunit.vision.qq9.a
    public void B(@NotNull SQLiteConnection db, @NotNull Context context, @NotNull String[] dbKey) {
        Intrinsics.checkNotNullParameter(db, "db");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dbKey, "dbKey");
        vm4.a.c(db, context, dbKey);
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    @NotNull
    public String C() {
        return "user_birthday";
    }

    @Override // com.oplus.aiunit.vision.qq9.a
    @NotNull
    public String D() {
        return "bak_database.db";
    }

    @Override // com.oplus.aiunit.vision.qq9
    @NotNull
    public String E(int sportMode, @Nullable String sportName, @Nullable String runExtra, @Nullable String deviceCategory) {
        Integer numIsThirdpartySports;
        Context contextA = jf8.a();
        RunExtra runExtra2 = (RunExtra) nk8.a(runExtra, RunExtra.class);
        if (sportName != null && sportName.length() > 0 && ((runExtra2 != null && (numIsThirdpartySports = runExtra2.isThirdpartySports()) != null && numIsThirdpartySports.intValue() == 1) || Intrinsics.areEqual(deviceCategory, o56.i))) {
            return sportName;
        }
        Integer numE = fuf.e(sportMode);
        if (numE != null) {
            sportName = contextA.getString(numE.intValue());
        }
        if (bfk.f(sportMode)) {
            sportName = contextA.getString(fuf.c(runExtra2 != null ? runExtra2.getGameId() : 0));
        } else if (sportMode == 9 || sportMode == 12) {
            if ((sportName == null || sportName.length() == 0) && bfk.o(sportMode)) {
                sportName = contextA.getString(com.heytap.health.base.R$string.lib_base_yoga);
            }
        } else if (bfk.b(sportMode) && (sportName == null || sportName.length() == 0)) {
            sportName = contextA.getString(com.heytap.health.sport.R$string.sport_his_record_title_exclusive_custom_sports);
        }
        return sportName == null ? "" : sportName;
    }

    @Override // com.oplus.aiunit.vision.qq9.d
    @Nullable
    public String F(@NotNull OneTimeSport oneTimeSport) {
        Intrinsics.checkNotNullParameter(oneTimeSport, "oneTimeSport");
        return null;
    }

    @Override // com.oplus.aiunit.vision.qq9.d
    public void G(@NotNull Integer[] requestDelayId) {
        Intrinsics.checkNotNullParameter(requestDelayId, "requestDelayId");
    }

    @Override // com.oplus.aiunit.vision.qq9.d
    public <T> T H(@NotNull Class<T> tClass) {
        Intrinsics.checkNotNullParameter(tClass, "tClass");
        return (T) k3h.b(tClass);
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    @NotNull
    public String I() {
        return "user_guide_status";
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    @NotNull
    public String J(@NotNull String spName, @NotNull String key, @NotNull String defaultValue) {
        Intrinsics.checkNotNullParameter(spName, "spName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String strU = hnh.m(spName).u(key, defaultValue);
        Intrinsics.checkNotNullExpressionValue(strU, "getString(...)");
        return strU;
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    public void K(@NotNull String spName, @NotNull String key, long value) {
        Intrinsics.checkNotNullParameter(spName, "spName");
        Intrinsics.checkNotNullParameter(key, "key");
        hnh.m(spName).A(key, value);
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    public void L(@NotNull String spName, @NotNull String key, int value) {
        Intrinsics.checkNotNullParameter(spName, "spName");
        Intrinsics.checkNotNullParameter(key, "key");
        hnh.m(spName).z(key, value);
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    public void M(@NotNull String spName, @NotNull String key, boolean value) {
        Intrinsics.checkNotNullParameter(spName, "spName");
        Intrinsics.checkNotNullParameter(key, "key");
        hnh.m(spName).D(key, value);
    }

    @Override // com.oplus.aiunit.vision.qq9.d
    @Nullable
    public OneTimeSport N(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return null;
    }

    @Override // com.oplus.aiunit.vision.qq9.a
    public void O(@NotNull SupportSQLiteDatabase db) {
        Intrinsics.checkNotNullParameter(db, "db");
        new an4().a(db);
    }

    @Override // com.oplus.aiunit.vision.qq9.a
    @Nullable
    public String P(@NotNull String TAG, @NotNull String userId, int encryptMode) {
        Intrinsics.checkNotNullParameter(TAG, "TAG");
        Intrinsics.checkNotNullParameter(userId, "userId");
        return i0(TAG, userId, "goal_key", "origin_goal_key", encryptMode);
    }

    @Override // com.oplus.aiunit.vision.qq9.d
    public void Q(@NotNull Integer[] requestDelayId) {
        Intrinsics.checkNotNullParameter(requestDelayId, "requestDelayId");
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    public long R(@NotNull String spName, @NotNull String key, long defaultValue) {
        Intrinsics.checkNotNullParameter(spName, "spName");
        Intrinsics.checkNotNullParameter(key, "key");
        return hnh.m(spName).r(key, defaultValue);
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    @NotNull
    public String S() {
        return "daily_event_stat_data_invalid_key";
    }

    @Override // com.oplus.aiunit.vision.qq9.d
    public <T> T T(@NotNull Class<T> tClass) {
        Intrinsics.checkNotNullParameter(tClass, "tClass");
        return (T) k3h.b(tClass);
    }

    @Override // com.oplus.aiunit.vision.qq9.a
    @Nullable
    public String U(@NotNull String content, @NotNull String pw, @NotNull String iv, int encryptMode) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(pw, "pw");
        Intrinsics.checkNotNullParameter(iv, "iv");
        return w.b(content, pw, iv, encryptMode);
    }

    @Override // com.oplus.aiunit.vision.qq9.a
    public void V() {
        new an4().e();
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    public int W(@NotNull String spName, @NotNull String key, int defaultValue) {
        Intrinsics.checkNotNullParameter(spName, "spName");
        Intrinsics.checkNotNullParameter(key, "key");
        return hnh.m(spName).p(key, defaultValue);
    }

    @Override // com.oplus.aiunit.vision.qq9.d
    @NotNull
    public String X(@NotNull Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        return "";
    }

    @Override // com.oplus.aiunit.vision.qq9.d
    public <T> T Y(@NotNull Class<T> tClass) {
        Intrinsics.checkNotNullParameter(tClass, "tClass");
        return (T) k3h.b(tClass);
    }

    @Override // com.oplus.aiunit.vision.qq9.d
    @NotNull
    public String Z() {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    @NotNull
    public String a() {
        return "max_steps_in_one_minute";
    }

    @Override // com.oplus.aiunit.vision.qq9.a
    public void a0() {
        new an4().c();
    }

    @Override // com.oplus.aiunit.vision.qq9.d
    public void b(@NotNull Integer[] requestDelayId) {
        Intrinsics.checkNotNullParameter(requestDelayId, "requestDelayId");
    }

    @Override // com.oplus.aiunit.vision.qq9.a
    @NotNull
    public String b0(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return vm4.a.b(context);
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    @NotNull
    public String c() {
        return "delete_user_data_by_scene";
    }

    @Override // com.oplus.aiunit.vision.qq9
    @NotNull
    public String c0() {
        String strK = xim.k();
        Intrinsics.checkNotNullExpressionValue(strK, "getDataClient(...)");
        return strK;
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    @NotNull
    public Set<String> d(@NotNull String spName, @NotNull String key, @NotNull Set<String> defaultValue) {
        Intrinsics.checkNotNullParameter(spName, "spName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Set<String> setV = hnh.m(spName).v(key, defaultValue);
        Intrinsics.checkNotNullExpressionValue(setV, "getStringSet(...)");
        return setV;
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    public boolean d0(@NotNull String spName, @NotNull String key, boolean defaultValue) {
        Intrinsics.checkNotNullParameter(spName, "spName");
        Intrinsics.checkNotNullParameter(key, "key");
        return hnh.m(spName).h(key, defaultValue);
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    @NotNull
    public String e(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        String strG = o6b.g(string);
        Intrinsics.checkNotNullExpressionValue(strG, "strToMD5(...)");
        return strG;
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    @NotNull
    public String e0() {
        return "day_sleep_size_";
    }

    @Override // com.oplus.aiunit.vision.qq9.a
    public void f(boolean flag) {
        an4.INSTANCE.b(flag);
    }

    @Override // com.oplus.aiunit.vision.qq9.a
    public boolean f0() {
        return an4.INSTANCE.a();
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    public int g() {
        return 350;
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    @NotNull
    public String g0() {
        return "steps_calories_threshold";
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    public int getInt(@NotNull String key, int defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return hnh.l().p(key, defaultValue);
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    public long getLong(@NotNull String key, long defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        return hnh.l().r(key, defaultValue);
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    @NotNull
    public String h() {
        return "last_record_end_timestamp";
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    public void h0(@NotNull String spName, @NotNull String key, @NotNull Set<String> value) {
        Intrinsics.checkNotNullParameter(spName, "spName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        hnh.m(spName).C(key, value);
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    @NotNull
    public String i() {
        return "MENSTRUAL_CYCLE_DELETE_TIME:";
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized String i0(String TAG, String userId, String key, String originKey, int encryptMode) {
        String strB;
        try {
            AesGcmAndroidKeyStore aesGcmAndroidKeyStoreA = AesGcmAndroidKeyStore.INSTANCE.a();
            if (1 == encryptMode) {
                boolean zM = aesGcmAndroidKeyStoreA.m(key, userId);
                wm4.c(TAG, "en has:" + zM + ", type:" + key);
                if (zM) {
                    strB = aesGcmAndroidKeyStoreA.b(key, userId);
                } else {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    String str = StringsKt.replace$default(string, "-", "", false, 4, (Object) null) + key;
                    aesGcmAndroidKeyStoreA.c(key, str, userId);
                    strB = str;
                }
            } else if (2 == encryptMode) {
                boolean zM2 = aesGcmAndroidKeyStoreA.m(key, userId);
                wm4.c(TAG, "de has:" + zM2 + ", type:" + key);
                strB = zM2 ? aesGcmAndroidKeyStoreA.b(key, userId) : Intrinsics.areEqual("origin_hw_key", originKey) ? uy6.a(jf8.a(), "RQNZbm3DYlJG3ZcUbwmIqNcjX24Q6oU=") : Intrinsics.areEqual("origin_goal_key", originKey) ? uy6.a(jf8.a(), "1XQnEjJeV5MVckr+GnI9vTPl9s/EazA=") : null;
            }
            if (strB != null) {
                return strB;
            }
            wm4.b(TAG, "key is null");
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    @NotNull
    public String j() {
        return "user_gender";
    }

    @Override // com.oplus.aiunit.vision.qq9.d
    public void k(@NotNull Integer[] requestDelayId) {
        Intrinsics.checkNotNullParameter(requestDelayId, "requestDelayId");
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    @NotNull
    public String l() {
        return "gomore_init_timestamp";
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    public void m(@NotNull String spName) {
        Intrinsics.checkNotNullParameter(spName, "spName");
        hnh.m(spName).d(true);
    }

    @Override // com.oplus.aiunit.vision.qq9.d
    @NotNull
    public String n(@NotNull String string) throws Exception {
        Intrinsics.checkNotNullParameter(string, "string");
        String strE = gl8.e(string);
        Intrinsics.checkNotNullExpressionValue(strE, "encrypt(...)");
        return strE;
    }

    @Override // com.oplus.aiunit.vision.qq9.d
    public <T> T o(@NotNull Class<T> tClass) {
        Intrinsics.checkNotNullParameter(tClass, "tClass");
        return (T) k3h.b(tClass);
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    public void p(@NotNull String spName, @NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(spName, "spName");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        hnh.m(spName).B(key, value);
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    public void put(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        hnh.l().B(key, value);
    }

    @Override // com.oplus.aiunit.vision.qq9.a
    public void q(boolean flag) {
        an4.INSTANCE.c(flag);
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    public void r(@NotNull String key, int value) {
        Intrinsics.checkNotNullParameter(key, "key");
        hnh.l().z(key, value);
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    public void s(@NotNull String key, long value) {
        Intrinsics.checkNotNullParameter(key, "key");
        hnh.l().A(key, value);
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    @NotNull
    public String t() {
        return "last_use_health_timestamp";
    }

    @Override // com.oplus.aiunit.vision.qq9
    public double u(double dis, int sportMode, double floors) {
        return kel.d(dis, sportMode, floors);
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    @NotNull
    public String v() {
        return "CalGoal_";
    }

    @Override // com.oplus.aiunit.vision.qq9.c
    @NotNull
    public String w() {
        return "max_calories_in_one_minute";
    }

    @Override // com.oplus.aiunit.vision.qq9.a
    @Nullable
    public String x() {
        return uy6.a(jf8.a(), "RQNZbm3DYlJG3ZcUbwmIqNcjX24Q6oU=");
    }

    @Override // com.oplus.aiunit.vision.qq9.a
    @Nullable
    public String y(@NotNull String TAG, @NotNull String userId, int encryptMode) {
        Intrinsics.checkNotNullParameter(TAG, "TAG");
        Intrinsics.checkNotNullParameter(userId, "userId");
        return i0(TAG, userId, "hw_key", "origin_hw_key", encryptMode);
    }

    @Override // com.oplus.aiunit.vision.qq9
    public int z() {
        return 0;
    }
}
