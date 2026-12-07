package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.heytap.databaseengine.model.OneTimeSport;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DBDataCollection;
import com.heytap.health.band.cities.CityBean;
import java.util.Set;
import kotlin.Metadata;
import net.zetetic.database.sqlcipher.SQLiteConnection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001:\u0004\u0013\u0014\u0015\u0016J'\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\rJ5\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/qq9;", "", "", "dis", "", "sportMode", "floors", "u", "(DID)D", "", "c0", "()Ljava/lang/String;", "z", "()I", "sportName", "runExtra", "deviceCategory", ExifInterface.LONGITUDE_EAST, "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "b", "c", "d", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface qq9 {

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J)\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\t\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\t\u0010\nJ)\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u000b\u0010\bJ1\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\nJ\u000f\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0015H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0015H&¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0012H&¢\u0006\u0004\b \u0010\u0014J\u0017\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H&¢\u0006\u0004\b#\u0010$J-\u0010(\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020&H&¢\u0006\u0004\b(\u0010)¨\u0006*À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/qq9$a;", "", "", "TAG", "userId", "", "encryptMode", "y", "(Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;", "x", "()Ljava/lang/String;", "P", DBDataCollection.CONTENT, "pw", "iv", "U", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ljava/lang/String;", "D", "", "a0", "()V", "", "f0", "()Z", CityBean.FLAG, "q", "(Z)V", "f", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db", UserInfo.SEX_OTHER, "(Landroidx/sqlite/db/SupportSQLiteDatabase;)V", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Landroid/content/Context;", "context", "b0", "(Landroid/content/Context;)Ljava/lang/String;", "Lnet/zetetic/database/sqlcipher/SQLiteConnection;", "", "dbKey", "B", "(Lnet/zetetic/database/sqlcipher/SQLiteConnection;Landroid/content/Context;[Ljava/lang/String;)V", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface a {
        void B(@NotNull SQLiteConnection db, @NotNull Context context, @NotNull String[] dbKey);

        @NotNull
        String D();

        void O(@NotNull SupportSQLiteDatabase db);

        @Nullable
        String P(@NotNull String TAG, @NotNull String userId, int encryptMode);

        @Nullable
        String U(@NotNull String content, @NotNull String pw, @NotNull String iv, int encryptMode);

        void V();

        void a0();

        @NotNull
        String b0(@NotNull Context context);

        void f(boolean flag);

        boolean f0();

        void q(boolean flag);

        @Nullable
        String x();

        @Nullable
        String y(@NotNull String TAG, @NotNull String userId, int encryptMode);
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/qq9$b;", "", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface b {
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b)\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\tH&¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0004H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\tH&¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010 \u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0004H&¢\u0006\u0004\b \u0010!J'\u0010\"\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\tH&¢\u0006\u0004\b\"\u0010#J'\u0010$\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0002H&¢\u0006\u0004\b$\u0010%J'\u0010&\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0015H&¢\u0006\u0004\b&\u0010'J3\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H&¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0002H&¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00022\u0006\u0010,\u001a\u00020\u0002H&¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0002H&¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0002H&¢\u0006\u0004\b1\u00100J\u000f\u00102\u001a\u00020\u0002H&¢\u0006\u0004\b2\u00100J\u000f\u00103\u001a\u00020\u0002H&¢\u0006\u0004\b3\u00100J\u000f\u00104\u001a\u00020\u0002H&¢\u0006\u0004\b4\u00100J\u000f\u00105\u001a\u00020\u0002H&¢\u0006\u0004\b5\u00100J\u000f\u00106\u001a\u00020\u0002H&¢\u0006\u0004\b6\u00100J\u000f\u00107\u001a\u00020\u0002H&¢\u0006\u0004\b7\u00100J\u000f\u00108\u001a\u00020\u0002H&¢\u0006\u0004\b8\u00100J\u000f\u00109\u001a\u00020\u0004H&¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0004H&¢\u0006\u0004\b;\u0010:J\u000f\u0010<\u001a\u00020\u0002H&¢\u0006\u0004\b<\u00100J\u000f\u0010=\u001a\u00020\u0002H&¢\u0006\u0004\b=\u00100J\u000f\u0010>\u001a\u00020\u0002H&¢\u0006\u0004\b>\u00100J\u000f\u0010?\u001a\u00020\u0002H&¢\u0006\u0004\b?\u00100J\u000f\u0010@\u001a\u00020\u0002H&¢\u0006\u0004\b@\u00100¨\u0006AÀ\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/qq9$c;", "", "", "key", "", "value", "", "r", "(Ljava/lang/String;I)V", "", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;J)V", "put", "(Ljava/lang/String;Ljava/lang/String;)V", "spName", "L", "(Ljava/lang/String;Ljava/lang/String;I)V", "K", "(Ljava/lang/String;Ljava/lang/String;J)V", TtmlNode.TAG_P, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "M", "(Ljava/lang/String;Ljava/lang/String;Z)V", "", "h0", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)V", "defaultValue", "getInt", "(Ljava/lang/String;I)I", "getLong", "(Ljava/lang/String;J)J", ExifInterface.LONGITUDE_WEST, "(Ljava/lang/String;Ljava/lang/String;I)I", "R", "(Ljava/lang/String;Ljava/lang/String;J)J", "J", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "d0", "(Ljava/lang/String;Ljava/lang/String;Z)Z", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;)V", TypedValues.Custom.S_STRING, "e", "(Ljava/lang/String;)Ljava/lang/String;", "I", "()Ljava/lang/String;", "j", "C", "g0", "c", CmcdData.OBJECT_TYPE_INIT_SEGMENT, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "w", "S", "g", "()I", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "t", "v", "e0", CmcdData.STREAMING_FORMAT_HLS, CmcdData.STREAM_TYPE_LIVE, "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface c {
        int A();

        @NotNull
        String C();

        @NotNull
        String I();

        @NotNull
        String J(@NotNull String spName, @NotNull String key, @NotNull String defaultValue);

        void K(@NotNull String spName, @NotNull String key, long value);

        void L(@NotNull String spName, @NotNull String key, int value);

        void M(@NotNull String spName, @NotNull String key, boolean value);

        long R(@NotNull String spName, @NotNull String key, long defaultValue);

        @NotNull
        String S();

        int W(@NotNull String spName, @NotNull String key, int defaultValue);

        @NotNull
        String a();

        @NotNull
        String c();

        @NotNull
        Set<String> d(@NotNull String spName, @NotNull String key, @NotNull Set<String> defaultValue);

        boolean d0(@NotNull String spName, @NotNull String key, boolean defaultValue);

        @NotNull
        String e(@NotNull String string);

        @NotNull
        String e0();

        int g();

        @NotNull
        String g0();

        int getInt(@NotNull String key, int defaultValue);

        long getLong(@NotNull String key, long defaultValue);

        @NotNull
        String h();

        void h0(@NotNull String spName, @NotNull String key, @NotNull Set<String> value);

        @NotNull
        String i();

        @NotNull
        String j();

        @NotNull
        String l();

        void m(@NotNull String spName);

        void p(@NotNull String spName, @NotNull String key, @NotNull String value);

        void put(@NotNull String key, @NotNull String value);

        void r(@NotNull String key, int value);

        void s(@NotNull String key, long value);

        @NotNull
        String t();

        @NotNull
        String v();

        @NotNull
        String w();
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ#\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH&¢\u0006\u0004\b\n\u0010\rJ#\u0010\u000e\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH&¢\u0006\u0004\b\u000e\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0015\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&¢\u0006\u0004\b\u0015\u0010\u0014J\u001d\u0010\u0016\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&¢\u0006\u0004\b\u0016\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH&¢\u0006\u0004\b\u0017\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\u0002H&¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001e\u001a\u00020\u0002H&¢\u0006\u0004\b\u001f\u0010 J#\u0010!\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH&¢\u0006\u0004\b!\u0010\rJ#\u0010\"\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH&¢\u0006\u0004\b\"\u0010\r¨\u0006#À\u0006\u0003"}, d2 = {"Lcom/oplus/aiunit/vision/qq9$d;", "", "", TypedValues.Custom.S_STRING, "n", "(Ljava/lang/String;)Ljava/lang/String;", "", "e", "X", "(Ljava/lang/Throwable;)Ljava/lang/String;", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/lang/Class;", "tClass", "(Ljava/lang/Class;)Ljava/lang/Object;", "o", "", "", "requestDelayId", "", "Q", "([Ljava/lang/Integer;)V", "k", "G", "b", "Z", "()Ljava/lang/String;", "Lcom/heytap/databaseengine/model/OneTimeSport;", "oneTimeSport", UserInfo.SEX_FEMALE, "(Lcom/heytap/databaseengine/model/OneTimeSport;)Ljava/lang/String;", "filePath", "N", "(Ljava/lang/String;)Lcom/heytap/databaseengine/model/OneTimeSport;", "H", "Y", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface d {
        @Nullable
        String F(@NotNull OneTimeSport oneTimeSport);

        void G(@NotNull Integer[] requestDelayId);

        <T> T H(@NotNull Class<T> tClass);

        @Nullable
        OneTimeSport N(@NotNull String filePath);

        void Q(@NotNull Integer[] requestDelayId);

        <T> T T(@NotNull Class<T> tClass);

        @NotNull
        String X(@NotNull Throwable e);

        <T> T Y(@NotNull Class<T> tClass);

        @NotNull
        String Z();

        void b(@NotNull Integer[] requestDelayId);

        void k(@NotNull Integer[] requestDelayId);

        @NotNull
        String n(@NotNull String string);

        <T> T o(@NotNull Class<T> tClass);
    }

    @NotNull
    String E(int sportMode, @Nullable String sportName, @Nullable String runExtra, @Nullable String deviceCategory);

    @NotNull
    String c0();

    double u(double dis, int sportMode, double floors);

    int z();
}
