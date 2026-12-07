package com.heytap.databaseengineservice.store.datamoving;

import android.content.Context;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.media3.common.MimeTypes;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.callback.ICommonListener;
import com.heytap.databaseengine.model.SportHealthData;
import com.heytap.databaseengine.model.UserGoalInfo;
import com.heytap.databaseengineservice.db.AppDatabase;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.store.datamoving.DataMovingUtil;
import com.heytap.databaseengineservice.store.datamoving.b;
import com.heytap.databaseengineservice.store.datamoving.c;
import com.heytap.databaseengineservice.store.datamoving.e;
import com.heytap.databaseengineservice.store.datamoving.f;
import com.heytap.databaseengineservice.store.datamoving.g;
import com.heytap.databaseengineservice.store.datamoving.h;
import com.heytap.databaseengineservice.store.datamoving.i;
import com.heytap.databaseengineservice.store.datamoving.j;
import com.heytap.databaseengineservice.store.datamoving.k;
import com.heytap.databaseengineservice.store.datamoving.l;
import com.heytap.databaseengineservice.store.datamoving.m;
import com.heytap.sportwatch.proto.ScreenMirrorSportProto;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.k25;
import com.oplus.aiunit.vision.nk8;
import com.oplus.aiunit.vision.qm;
import com.oplus.aiunit.vision.wm4;
import com.oplus.aiunit.vision.xwa;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/heytap/databaseengineservice/store/datamoving/DataMovingUtil;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Companion", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class DataMovingUtil {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public static volatile DataStore<Preferences> b;

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\bD\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\u0015J\r\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001aJA\u0010\"\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00062\u001a\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\u001f\u0012\f\u0012\n\u0012\u0004\u0012\u00020 \u0018\u00010\b0\u001e¢\u0006\u0004\b\"\u0010#JA\u0010$\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u00062\u001a\u0010!\u001a\u0016\u0012\u0004\u0012\u00020\u001c\u0012\f\u0012\n\u0012\u0004\u0012\u00020 \u0018\u00010\b0\u001e¢\u0006\u0004\b$\u0010#J1\u0010(\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u001e¢\u0006\u0004\b(\u0010)J5\u0010*\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b*\u0010+J'\u0010,\u001a\u00020\f2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010/R*\u00102\u001a\n\u0012\u0004\u0012\u000201\u0018\u0001008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0014\u00108\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010:\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b:\u00109R\u0014\u0010;\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b;\u00109R\u0014\u0010<\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u00109R\u0014\u0010=\u001a\u00020\u001c8\u0006X\u0086T¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010?\u001a\u00020\u001c8\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u0010>R\u0014\u0010@\u001a\u00020\u001c8\u0006X\u0086T¢\u0006\u0006\n\u0004\b@\u0010>R\u0014\u0010A\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bA\u00109R\u0014\u0010B\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bB\u00109R\u0014\u0010C\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bC\u00109R\u0014\u0010D\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u00109R\u0014\u0010E\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bE\u00109R\u0014\u0010F\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bF\u00109R\u0014\u0010G\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bG\u00109R\u0014\u0010H\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bH\u00109R\u0014\u0010I\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bI\u00109R\u0014\u0010J\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bJ\u00109R\u0014\u0010K\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bK\u00109R\u0014\u0010L\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bL\u00109R\u0014\u0010M\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bM\u00109R\u0014\u0010N\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bN\u00109R\u0014\u0010O\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bO\u00109R\u0014\u0010P\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bP\u00109R\u0014\u0010Q\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bQ\u00109R\u0014\u0010R\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bR\u00109R\u0014\u0010S\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bS\u00109R\u0014\u0010T\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bT\u00109R\u0014\u0010U\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bU\u00109R\u0014\u0010V\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bV\u00109R\u0014\u0010W\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bW\u00109R\u0014\u0010X\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bX\u00109R\u0014\u0010Y\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bY\u00109R\u0014\u0010Z\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bZ\u00109R\u0014\u0010[\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b[\u00109R\u0014\u0010\\\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\\\u00109R\u0014\u0010]\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b]\u00109R\u0014\u0010^\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b^\u00109R\u0014\u0010_\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b_\u00109R\u0014\u0010`\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b`\u00109R\u0014\u0010a\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\ba\u00109R\u0014\u0010b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bb\u00109R\u0014\u0010c\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bc\u00109R\u0014\u0010d\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bd\u00109R\u0014\u0010e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\be\u00109R\u0014\u0010f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bf\u00109R\u0014\u0010g\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bg\u00109R\u0014\u0010h\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\bh\u00109R\u0014\u0010i\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bi\u00109R\u0014\u0010j\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bj\u00109R\u0014\u0010k\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bk\u00109R\u0014\u0010l\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bl\u00109R\u0014\u0010m\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bm\u00109R\u0014\u0010n\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bn\u00109R\u0014\u0010o\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bo\u00109R\u0014\u0010p\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bp\u00109R\u0014\u0010q\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bq\u00109R\u0014\u0010r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\br\u00109R\u0014\u0010s\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bs\u00109R\u0014\u0010t\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bt\u00109¨\u0006u"}, d2 = {"Lcom/heytap/databaseengineservice/store/datamoving/DataMovingUtil$Companion;", "", "<init>", "()V", "Lcom/heytap/databaseengineservice/db/AppDatabase;", "mDB", "", "ssoid", "", "typeList", "Lcom/heytap/databaseengine/callback/ICommonListener;", "listener", "", "k", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;Ljava/util/List;Lcom/heytap/databaseengine/callback/ICommonListener;)V", "folderPath", "q", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/databaseengine/callback/ICommonListener;)V", "filePath", "text", "d", "(Ljava/lang/String;Ljava/lang/String;)V", "sourceFolderPath", "destinationFolderPath", "e", "g", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "", DataCollection.COUNT, "Lkotlin/Function1;", "", "Lcom/heytap/databaseengine/model/SportHealthData;", "queryRangeDataDescWithLimit", CmcdData.STREAM_TYPE_LIVE, "(Lcom/heytap/databaseengineservice/db/AppDatabase;ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V", "n", "Ljava/io/File;", "file", "saveEntity", "r", "(Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/io/File;Lkotlin/jvm/functions/Function1;)V", "j", "(Ljava/lang/String;Ljava/util/List;Lcom/heytap/databaseengine/callback/ICommonListener;Lcom/heytap/databaseengineservice/db/AppDatabase;)V", TtmlNode.TAG_P, "(Ljava/io/File;Lcom/heytap/databaseengineservice/db/AppDatabase;Ljava/lang/String;)V", "f", "(Ljava/lang/String;)V", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "dataStore", "Landroidx/datastore/core/DataStore;", CmcdData.STREAMING_FORMAT_HLS, "()Landroidx/datastore/core/DataStore;", "t", "(Landroidx/datastore/core/DataStore;)V", "TAG", "Ljava/lang/String;", "DATA_MOVING_FOLDER", "SNORE_AUDIO_EDIT_FOLDER", "SNORE_AUDIO_FOLDER", "SMALL_DATA_COUNT", "I", "MEDIUM_DATA_COUNT", "BIG_DATA_COUNT", "STEP_DETAIL_FILE_NAME", "STEP_STAT_FILE_NAME", "HEART_RATE_DETAIL_FILE_NAME", "HEART_RATE_STAT_FILE_NAME", "HEART_RATE_WARNING_FILE_NAME", "SLEEP_DETAIL_FILE_NAME", "SLEEP_STAT_FILE_NAME", "BREATH_RATE_FILE_NAME", "SLEEP_INDEX_FILE_NAME", "DISTURB_SLEEP_FILE_NAME", "DISTURB_SLEEP_STAT_FILE_NAME", "SLEEP_DAY_STAT_FILE_NAME", "OSA_RESULT_FILE_NAME", "SNORE_ENV_NOISE_FILE_NAME", "SNORE_FEATURE_FILE_NAME", "SNORE_DB_FILE_INFO_FILE_NAME", "HRV_FILE_NAME", "SENSOR_OSA_FILE_NAME", "STRESS_FILE_NAME", "STRESS_DATA_STAT_FILE_NAME", "SPO2_FILE_NAME", "SPO2_DATA_STAT_FILE_NAME", "SPO2_WARNING_FILE_NAME", "HEALTH_ORIGIN_DATA_FILE_NAME", "ONE_TIME_SPORT_FILE_NAME", "ONE_TIME_SPORT_STAT_FILE_NAME", "ONE_TIME_SPORT_METADATA_FILE_NAME", "EXERCISE_INTENSITY_FILE_NAME", "EXERCISE_LOAD_FILE_NAME", "RELAX_FILE_NAME", "RELAX_STAT_FILE_NAME", "CERVICAL_SPINE_FILE_NAME", "CERVICAL_SPINE_ACTION_FILE_NAME", "PHYSICAL_MENTAL_FILE_NAME", "PHYSICAL_MENTAL_STAT_FILE_NAME", "PHYSICAL_MENTAL_ACHIEVEMENT_FILE_NAME", "WRIST_TEMPERATURE_FILE_NAME", "WRIST_TEMPERATURE_STAT_FILE_NAME", "ECG_RECORD_FILE_NAME", "ASSESSMENT_RECORD_FILE_NAME", "DATA_MOVING_TYPE_DAILY_ACTIVITY", "DATA_MOVING_TYPE_HEART_RATE", "DATA_MOVING_TYPE_SLEEP", "DATA_MOVING_TYPE_STRESS", "DATA_MOVING_TYPE_SPO2", "DATA_MOVING_TYPE_SPORT_RECORD", "DATA_MOVING_TYPE_RELAX", "DATA_MOVING_TYPE_CERVICAL_SPINE", "DATA_MOVING_TYPE_PHYSICAL_MENTAL", "DATA_MOVING_TYPE_WRIST_TEMPERATURE", "DATA_MOVING_TYPE_ECG_RECORD", "DATA_MOVING_TYPE_ASSESSMENT_RECORD", "databaseengineservice_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDataMovingUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataMovingUtil.kt\ncom/heytap/databaseengineservice/store/datamoving/DataMovingUtil$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,597:1\n1869#2,2:598\n13472#3,2:600\n*S KotlinDebug\n*F\n+ 1 DataMovingUtil.kt\ncom/heytap/databaseengineservice/store/datamoving/DataMovingUtil$Companion\n*L\n146#1:598,2\n494#1:600,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final void m(Function1 function1, Ref.LongRef longRef, Ref.IntRef intRef, String str) throws IOException {
            List list = (List) function1.invoke(Long.valueOf(longRef.element));
            List list2 = list;
            if (list2 == null || list2.isEmpty()) {
                intRef.element = 0;
                return;
            }
            int size = list.size();
            intRef.element = size;
            longRef.element = ((SportHealthData) list.get(size - 1)).getStartTimestamp();
            DataMovingUtil.INSTANCE.d(str, nk8.g(list) + "\r\n");
        }

        public static final void o(Function1 function1, Ref.IntRef intRef, Ref.IntRef intRef2, String str) throws IOException {
            List list = (List) function1.invoke(Integer.valueOf(intRef.element));
            List list2 = list;
            if (list2 == null || list2.isEmpty()) {
                intRef2.element = 0;
                return;
            }
            int size = list.size();
            intRef2.element = size;
            intRef.element = ((SportHealthData) list.get(size - 1)).getDate();
            DataMovingUtil.INSTANCE.d(str, nk8.g(list) + "\r\n");
        }

        public static final void s(File file, Function1 function1) throws InterruptedException, IOException {
            Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 1;
            BuildersKt__BuildersKt.runBlocking$default(null, new DataMovingUtil$Companion$saveDataToDB$1$1(intRef, file, null), 1, null);
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = 1;
            while (intRef2.element < intRef.element) {
                bufferedReader.readLine();
                intRef2.element++;
            }
            String line = bufferedReader.readLine();
            while (line != null && line.length() != 0) {
                function1.invoke(line);
                line = bufferedReader.readLine();
                intRef2.element++;
                BuildersKt__BuildersKt.runBlocking$default(null, new DataMovingUtil$Companion$saveDataToDB$1$2(file, intRef2, null), 1, null);
            }
            bufferedReader.close();
        }

        public final void d(@NotNull String filePath, @NotNull String text) throws IOException {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(text, "text");
            String separator = File.separator;
            Intrinsics.checkNotNullExpressionValue(separator, "separator");
            String strSubstring = filePath.substring(StringsKt.lastIndexOf$default((CharSequence) filePath, separator, 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            wm4.c("DataMovingUtil", "append file data, file name:" + strSubstring);
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(filePath, true));
            bufferedWriter.append((CharSequence) text);
            bufferedWriter.close();
        }

        public final void e(@NotNull String sourceFolderPath, @NotNull String destinationFolderPath) {
            Intrinsics.checkNotNullParameter(sourceFolderPath, "sourceFolderPath");
            Intrinsics.checkNotNullParameter(destinationFolderPath, "destinationFolderPath");
            try {
                if (FilesKt.copyRecursively$default(new File(sourceFolderPath), new File(destinationFolderPath), true, null, 4, null)) {
                    wm4.c("DataMovingUtil", "copyFolder() success, src:" + sourceFolderPath);
                }
            } catch (IOException e) {
                wm4.c("DataMovingUtil", "copyFolder, e:" + e.getMessage() + ", src:" + sourceFolderPath);
            }
        }

        public final void f(String folderPath) {
            File file = new File(folderPath);
            if (!file.exists()) {
                file.mkdirs();
                return;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        Companion companion = DataMovingUtil.INSTANCE;
                        String absolutePath = file2.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        companion.f(absolutePath);
                    } else {
                        file2.delete();
                    }
                }
            }
        }

        @NotNull
        public final String g() {
            return jf8.a().getFilesDir().getAbsolutePath() + File.separator + "DataMoving";
        }

        @Nullable
        public final DataStore<Preferences> h() {
            return DataMovingUtil.b;
        }

        @NotNull
        public final String i() {
            String absolutePath = jf8.a().getFilesDir().getAbsolutePath();
            String str = File.separator;
            return absolutePath + str + MimeTypes.BASE_TYPE_AUDIO + str + "edit";
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        @JvmStatic
        public final synchronized void j(String ssoid, List<String> typeList, ICommonListener listener, AppDatabase mDB) {
            try {
                wm4.c("DataMovingUtil", "read data start, type:" + typeList);
                f(g());
                try {
                    for (String str : CollectionsKt.distinct(typeList)) {
                        int iHashCode = str.hashCode();
                        switch (iHashCode) {
                            case 49:
                                if (str.equals("1")) {
                                    c.Companion companion = c.INSTANCE;
                                    companion.g(mDB, ssoid);
                                    companion.e(mDB, ssoid);
                                    break;
                                } else {
                                    wm4.c("DataMovingUtil", "don't support migrate!");
                                    break;
                                }
                            case 50:
                                if (str.equals("2")) {
                                    e.Companion companion2 = e.INSTANCE;
                                    companion2.i(mDB, ssoid);
                                    companion2.g(mDB, ssoid);
                                    companion2.k(mDB, ssoid);
                                    break;
                                } else {
                                    wm4.c("DataMovingUtil", "don't support migrate!");
                                    break;
                                }
                            case 51:
                                if (str.equals("3")) {
                                    i.Companion companion3 = i.INSTANCE;
                                    companion3.s(mDB, ssoid);
                                    companion3.C(mDB, ssoid);
                                    companion3.q(mDB, ssoid);
                                    companion3.A(mDB, ssoid);
                                    companion3.u(mDB, ssoid);
                                    companion3.w(mDB, ssoid);
                                    companion3.y(mDB, ssoid);
                                    f.Companion companion4 = f.INSTANCE;
                                    companion4.p(mDB, ssoid);
                                    companion4.v(mDB, ssoid);
                                    companion4.x(mDB, ssoid);
                                    companion4.t(mDB, ssoid);
                                    companion4.n(mDB, ssoid);
                                    companion4.r(mDB, ssoid);
                                    break;
                                } else {
                                    wm4.c("DataMovingUtil", "don't support migrate!");
                                    break;
                                }
                            case 52:
                                if (str.equals("4")) {
                                    l.Companion companion5 = l.INSTANCE;
                                    companion5.g(mDB, ssoid);
                                    companion5.e(mDB, ssoid);
                                    break;
                                } else {
                                    wm4.c("DataMovingUtil", "don't support migrate!");
                                    break;
                                }
                            case 53:
                                if (str.equals("5")) {
                                    j.Companion companion6 = j.INSTANCE;
                                    companion6.m(mDB, ssoid);
                                    companion6.i(mDB, ssoid);
                                    companion6.o(mDB, ssoid);
                                    companion6.k(mDB, ssoid);
                                    break;
                                } else {
                                    wm4.c("DataMovingUtil", "don't support migrate!");
                                    break;
                                }
                            case 54:
                                if (str.equals("6")) {
                                    k.Companion companion7 = k.INSTANCE;
                                    companion7.s(mDB, ssoid);
                                    companion7.k(mDB, ssoid);
                                    companion7.q(mDB, ssoid);
                                    companion7.m(mDB, ssoid);
                                    companion7.o(mDB, ssoid);
                                    break;
                                } else {
                                    wm4.c("DataMovingUtil", "don't support migrate!");
                                    break;
                                }
                            case 55:
                                if (str.equals("7")) {
                                    h.Companion companion8 = h.INSTANCE;
                                    companion8.g(mDB, ssoid);
                                    companion8.e(mDB, ssoid);
                                    break;
                                } else {
                                    wm4.c("DataMovingUtil", "don't support migrate!");
                                    break;
                                }
                            case 56:
                                if (str.equals("8")) {
                                    b.Companion companion9 = b.INSTANCE;
                                    companion9.e(mDB, ssoid);
                                    companion9.g(mDB, ssoid);
                                    break;
                                } else {
                                    wm4.c("DataMovingUtil", "don't support migrate!");
                                    break;
                                }
                            case 57:
                                if (str.equals("9")) {
                                    g.Companion companion10 = g.INSTANCE;
                                    companion10.i(mDB, ssoid);
                                    companion10.k(mDB, ssoid);
                                    companion10.g(mDB, ssoid);
                                    break;
                                } else {
                                    wm4.c("DataMovingUtil", "don't support migrate!");
                                    break;
                                }
                            default:
                                switch (iHashCode) {
                                    case 1567:
                                        if (str.equals("10")) {
                                            m.Companion companion11 = m.INSTANCE;
                                            companion11.e(mDB, ssoid);
                                            companion11.g(mDB, ssoid);
                                            break;
                                        } else {
                                            wm4.c("DataMovingUtil", "don't support migrate!");
                                            break;
                                        }
                                    case 1568:
                                        if (str.equals("11")) {
                                            d.INSTANCE.c(mDB, ssoid);
                                            break;
                                        } else {
                                            wm4.c("DataMovingUtil", "don't support migrate!");
                                            break;
                                        }
                                    case 1569:
                                        if (str.equals(UserGoalInfo.MOVE_ABOUT_TIMES_GOAL_DEFAULT)) {
                                            a.INSTANCE.c(mDB, ssoid);
                                            break;
                                        } else {
                                            wm4.c("DataMovingUtil", "don't support migrate!");
                                            break;
                                        }
                                    default:
                                        wm4.c("DataMovingUtil", "don't support migrate!");
                                        break;
                                }
                        }
                    }
                    xwa.d(listener, 0, Collections.singletonList(g()));
                } catch (IOException e) {
                    String message = e.getMessage();
                    if (message == null || !StringsKt.contains$default((CharSequence) message, (CharSequence) "No space left on device", false, 2, (Object) null)) {
                        wm4.c("DataMovingUtil", "read data from db wt to file, " + e.getMessage());
                        xwa.a(listener, 101001, Collections.singletonList(e.getMessage()));
                    } else {
                        wm4.c("DataMovingUtil", "read data from db wt to file, " + e.getMessage());
                        xwa.a(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_REMOTE_REJECTED_VALUE, Collections.singletonList(e.getMessage()));
                    }
                    f(g());
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        @JvmStatic
        public final void k(@NotNull AppDatabase mDB, @NotNull String ssoid, @NotNull List<String> typeList, @NotNull ICommonListener listener) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            Intrinsics.checkNotNullParameter(typeList, "typeList");
            Intrinsics.checkNotNullParameter(listener, "listener");
            j(ssoid, typeList, listener, mDB);
        }

        public final void l(@NotNull AppDatabase mDB, int count, @NotNull final String filePath, @NotNull final Function1<? super Long, ? extends List<? extends SportHealthData>> queryRangeDataDescWithLimit) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(queryRangeDataDescWithLimit, "queryRangeDataDescWithLimit");
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.element = System.currentTimeMillis();
            final Ref.IntRef intRef = new Ref.IntRef();
            do {
                mDB.runInTransaction(new Runnable() { // from class: com.oplus.aiunit.vision.qy4
                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        DataMovingUtil.Companion.m(queryRangeDataDescWithLimit, longRef, intRef, filePath);
                    }
                });
            } while (intRef.element >= count);
        }

        public final void n(@NotNull AppDatabase mDB, int count, @NotNull final String filePath, @NotNull final Function1<? super Integer, ? extends List<? extends SportHealthData>> queryRangeDataDescWithLimit) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(queryRangeDataDescWithLimit, "queryRangeDataDescWithLimit");
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = h55.i(System.currentTimeMillis());
            final Ref.IntRef intRef2 = new Ref.IntRef();
            do {
                mDB.runInTransaction(new Runnable() { // from class: com.oplus.aiunit.vision.py4
                    @Override // java.lang.Runnable
                    public final void run() throws IOException {
                        DataMovingUtil.Companion.o(queryRangeDataDescWithLimit, intRef, intRef2, filePath);
                    }
                });
            } while (intRef2.element >= count);
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
        	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
         */
        public final void p(File file, AppDatabase mDB, String ssoid) throws IOException {
            wm4.c("DataMovingUtil", "save data to db from file, file name:" + file.getName());
            String name = file.getName();
            if (name != null) {
                switch (name.hashCode()) {
                    case -2142458506:
                        if (name.equals("physicalmentalstat.txt")) {
                            g.INSTANCE.s(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case -1926779299:
                        if (name.equals("sleepindex.txt")) {
                            i.INSTANCE.T(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case -1920514421:
                        if (name.equals("ecg.txt")) {
                            d.INSTANCE.e(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case -1893579710:
                        if (name.equals("spo2.txt")) {
                            j.INSTANCE.q(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case -1490721930:
                        if (name.equals("snoreenvnoise.txt")) {
                            f.INSTANCE.L(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case -1351888979:
                        if (name.equals("sleepstat.txt")) {
                            i.INSTANCE.W(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case -1156539888:
                        if (name.equals("cervicalspineaction.txt")) {
                            b.INSTANCE.l(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case -930439018:
                        if (name.equals("spo2stat.txt")) {
                            j.INSTANCE.w(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case -833057796:
                        if (name.equals("heartratestat.txt")) {
                            e.INSTANCE.p(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case -804075705:
                        if (name.equals("wristtemperature.txt")) {
                            m.INSTANCE.i(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case -682895430:
                        if (name.equals("disturbsleep.txt")) {
                            i.INSTANCE.K(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case -675019978:
                        if (name.equals("stress.txt")) {
                            l.INSTANCE.i(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case -409731374:
                        if (name.equals("onetimesportmetadata.txt")) {
                            k.INSTANCE.D(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case -318929861:
                        if (name.equals("sleepdaystat.txt")) {
                            i.INSTANCE.Q(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case -229787634:
                        if (name.equals("disturbsleepstat.txt")) {
                            i.INSTANCE.N(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case -163614412:
                        if (name.equals("stressdatastat.txt")) {
                            l.INSTANCE.l(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case -44155810:
                        if (name.equals("spo2warning.txt")) {
                            j.INSTANCE.z(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case -28569455:
                        if (name.equals("snoredbfileinfo.txt")) {
                            f.INSTANCE.I(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case -13855015:
                        if (name.equals("sleep.txt")) {
                            i.INSTANCE.H(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case -6254418:
                        if (name.equals("healthorigindata.txt")) {
                            j.INSTANCE.t(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case -5708270:
                        if (name.equals("relax.txt")) {
                            h.INSTANCE.i(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case 148807281:
                        if (name.equals("snorefeature.txt")) {
                            f.INSTANCE.O(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case 407668954:
                        if (name.equals("cervicalspine.txt")) {
                            b.INSTANCE.i(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case 613902327:
                        if (name.equals("onetimesportstat.txt")) {
                            k.INSTANCE.G(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case 615366946:
                        if (name.equals("physicalmental.txt")) {
                            g.INSTANCE.p(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case 632174400:
                        if (name.equals("exerciseload.txt")) {
                            k.INSTANCE.A(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case 657256642:
                        if (name.equals("breathrate.txt")) {
                            i.INSTANCE.E(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case 673051612:
                        if (name.equals("osaresult.txt")) {
                            f.INSTANCE.C(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case 715488005:
                        if (name.equals("sensorosa.txt")) {
                            f.INSTANCE.F(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case 827569045:
                        if (name.equals("assessmentrecord.txt")) {
                            a.INSTANCE.e(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case 1129787229:
                        if (name.equals("exerciseintensity.txt")) {
                            k.INSTANCE.x(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case 1185286702:
                        if (name.equals("hrv.txt")) {
                            f.INSTANCE.z(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case 1204295963:
                        if (name.equals("wristtemperaturestat.txt")) {
                            m.INSTANCE.l(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case 1320412195:
                        if (name.equals("onetimesport.txt")) {
                            k.INSTANCE.u(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case 1774834344:
                        if (name.equals("heartrate.txt")) {
                            e.INSTANCE.m(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case 1838756241:
                        if (name.equals("physicalmentalachievement.txt")) {
                            g.INSTANCE.m(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case 1850464870:
                        if (name.equals("relaxstat.txt")) {
                            h.INSTANCE.l(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case 1936903992:
                        if (name.equals("heartratewarning.txt")) {
                            e.INSTANCE.s(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case 2035231519:
                        if (name.equals("stepdetail.txt")) {
                            c.INSTANCE.k(mDB, file, ssoid);
                            return;
                        }
                        break;
                    case 2043798178:
                        if (name.equals("stepstat.txt")) {
                            c.INSTANCE.m(mDB, file, ssoid);
                            return;
                        }
                        break;
                }
            }
            wm4.c("DataMovingUtil", "don't need migrate data from noLogin to login user!");
        }

        @JvmStatic
        public final synchronized void q(@NotNull AppDatabase mDB, @NotNull String ssoid, @NotNull String folderPath, @NotNull ICommonListener listener) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(ssoid, "ssoid");
            Intrinsics.checkNotNullParameter(folderPath, "folderPath");
            Intrinsics.checkNotNullParameter(listener, "listener");
            wm4.c("DataMovingUtil", "save data to db from file start");
            File file = new File(folderPath);
            if (!file.exists()) {
                wm4.c("DataMovingUtil", "save data to db from file, folder not exist");
                xwa.d(listener, 101002, Collections.singletonList("save data to db from file but folder not exist"));
                return;
            }
            qm qmVar = qm.a;
            if (!Intrinsics.areEqual(qmVar.b(), ssoid) && !Intrinsics.areEqual(qmVar.a(), ssoid)) {
                wm4.c("DataMovingUtil", "save data to db from file, not valid user");
                xwa.d(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_UNSUPPORTED_VALUE, Collections.singletonList("save data to db from file, not valid user"));
                return;
            }
            try {
                Context contextA = jf8.a();
                Intrinsics.checkNotNullExpressionValue(contextA, "getAppContext(...)");
                t(k25.a(contextA));
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    Iterator it = ArrayIteratorKt.iterator(fileArrListFiles);
                    while (it.hasNext()) {
                        File file2 = (File) it.next();
                        Intrinsics.checkNotNull(file2);
                        p(file2, mDB, ssoid);
                        file2.delete();
                    }
                }
                xwa.d(listener, 0, new ArrayList());
                BuildersKt__BuildersKt.runBlocking$default(null, new DataMovingUtil$Companion$saveData$1(null), 1, null);
            } catch (Exception e) {
                String message = e.getMessage();
                if (message == null || !StringsKt.contains$default((CharSequence) message, (CharSequence) "No space left on device", false, 2, (Object) null)) {
                    wm4.c("DataMovingUtil", "save data to db from file, " + e.getMessage());
                    xwa.a(listener, 101002, Collections.singletonList(e.getMessage()));
                } else {
                    wm4.c("DataMovingUtil", "save data to db from file, " + e.getMessage());
                    xwa.a(listener, ScreenMirrorSportProto.ScreenMirrorResultCode.SCREEN_MIRROR_RESULT_REMOTE_REJECTED_VALUE, Collections.singletonList(e.getMessage()));
                }
            }
        }

        public final void r(@NotNull AppDatabase mDB, @NotNull final File file, @NotNull final Function1<? super String, Unit> saveEntity) {
            Intrinsics.checkNotNullParameter(mDB, "mDB");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(saveEntity, "saveEntity");
            mDB.runInTransaction(new Runnable() { // from class: com.oplus.aiunit.vision.ry4
                @Override // java.lang.Runnable
                public final void run() throws InterruptedException, IOException {
                    DataMovingUtil.Companion.s(file, saveEntity);
                }
            });
        }

        public final void t(@Nullable DataStore<Preferences> dataStore) {
            DataMovingUtil.b = dataStore;
        }

        public Companion() {
        }
    }

    @JvmStatic
    public static final void c(@NotNull AppDatabase appDatabase, @NotNull String str, @NotNull List<String> list, @NotNull ICommonListener iCommonListener) {
        INSTANCE.k(appDatabase, str, list, iCommonListener);
    }

    @JvmStatic
    public static final synchronized void d(@NotNull AppDatabase appDatabase, @NotNull String str, @NotNull String str2, @NotNull ICommonListener iCommonListener) {
        INSTANCE.q(appDatabase, str, str2, iCommonListener);
    }
}
