package com.heytap.httpdns;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.baselib.database.ITapDatabase;
import com.heytap.baselib.database.TapDatabase;
import com.heytap.common.bean.DnsType;
import com.heytap.httpdns.dnsList.AddressInfo;
import com.heytap.httpdns.domainUnit.DomainUnitEntity;
import com.heytap.httpdns.serverHost.ServerHostInfo;
import com.heytap.httpdns.whilteList.DomainWhiteEntity;
import com.oplus.aiunit.vision.ar9;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.s5f;
import com.oplus.aiunit.vision.y85;
import com.oplus.aiunit.vision.z65;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 @2\u00020\u0001:\u00014B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0013¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b#\u0010$J\u001b\u0010'\u001a\u00020\r2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\n¢\u0006\u0004\b'\u0010\u000fJ-\u0010(\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)J'\u0010+\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\n0*2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010\n¢\u0006\u0004\b.\u0010\u0011J\u001d\u0010/\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010\n2\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b/\u0010\u0015J-\u00102\u001a\u00020\r2\u0006\u00100\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u00062\f\u00101\u001a\b\u0012\u0004\u0012\u00020-0\n¢\u0006\u0004\b2\u00103R\u001b\u00108\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b:\u00105\u001a\u0004\b;\u0010<R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006F"}, d2 = {"Lcom/heytap/httpdns/HttpDnsDao;", "", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/n2b;", "logger", "", "processFlag", "<init>", "(Landroid/content/Context;Lcom/oplus/aiunit/vision/n2b;Ljava/lang/String;)V", "", "Lcom/heytap/httpdns/whilteList/DomainWhiteEntity;", "dnList", "", "u", "(Ljava/util/List;)V", "k", "()Ljava/util/List;", "host", "Lcom/heytap/httpdns/domainUnit/DomainUnitEntity;", "j", "(Ljava/lang/String;)Ljava/util/List;", DomainUnitEntity.COLUMN_AUG, "f", "(Ljava/lang/String;Ljava/lang/String;)V", "setInfo", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/httpdns/domainUnit/DomainUnitEntity;)V", "Lcom/heytap/common/bean/DnsType;", "dnsType", "carrier", "Lcom/heytap/httpdns/dnsList/AddressInfo;", CmcdData.OBJECT_TYPE_MANIFEST, "(Ljava/lang/String;Lcom/heytap/common/bean/DnsType;Ljava/lang/String;)Lcom/heytap/httpdns/dnsList/AddressInfo;", "addressInfo", "r", "(Lcom/heytap/httpdns/dnsList/AddressInfo;)V", "Lokhttp3/httpdns/IpInfo;", "ipList", CmcdData.STREAM_TYPE_LIVE, "o", "(Ljava/lang/String;Lcom/heytap/common/bean/DnsType;Ljava/lang/String;)Ljava/util/List;", "", "n", "(Lcom/heytap/common/bean/DnsType;)Ljava/util/Map;", "Lcom/heytap/httpdns/serverHost/ServerHostInfo;", TtmlNode.TAG_P, "q", ServerHostInfo.COLUMN_PRESET_HOST, "list", "t", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lkotlin/Lazy;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()Ljava/lang/String;", "dbName", "Lcom/heytap/baselib/database/TapDatabase;", "b", CmcdData.STREAMING_FORMAT_HLS, "()Lcom/heytap/baselib/database/TapDatabase;", "database", "c", "Landroid/content/Context;", "g", "()Landroid/content/Context;", "d", "Lcom/oplus/aiunit/vision/n2b;", "e", "Ljava/lang/String;", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class HttpDnsDao {
    public static volatile HttpDnsDao f;

    /* renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final Lazy dbName;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Lazy database;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: d, reason: from kotlin metadata */
    public final n2b logger;

    /* renamed from: e, reason: from kotlin metadata */
    public String processFlag;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/heytap/httpdns/HttpDnsDao$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/n2b;", "logger", "", "processFlag", "appIdSuffix", "Lcom/heytap/httpdns/HttpDnsDao;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/n2b;Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/httpdns/HttpDnsDao;", "DATABASE", "Lcom/heytap/httpdns/HttpDnsDao;", "DB_NAME_BASE", "Ljava/lang/String;", "", "DB_VERSION", "I", "TAG", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    /* renamed from: com.heytap.httpdns.HttpDnsDao$a, reason: from kotlin metadata */
    public static final class Companion {
        public Companion() {
        }

        public static /* synthetic */ HttpDnsDao b(Companion companion, Context context, n2b n2bVar, String str, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                n2bVar = null;
            }
            if ((i & 4) != 0) {
                str = "";
            }
            if ((i & 8) != 0) {
                str2 = "";
            }
            return companion.a(context, n2bVar, str, str2);
        }

        @NotNull
        public final HttpDnsDao a(@NotNull Context context, @Nullable n2b logger, @Nullable String processFlag, @NotNull String appIdSuffix) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(appIdSuffix, "appIdSuffix");
            if (HttpDnsDao.f == null) {
                synchronized (HttpDnsDao.class) {
                    try {
                        if (HttpDnsDao.f == null) {
                            HttpDnsDao.f = new HttpDnsDao(context, logger, processFlag, null);
                        }
                        Unit unit = Unit.INSTANCE;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            HttpDnsDao httpDnsDao = HttpDnsDao.f;
            Intrinsics.checkNotNull(httpDnsDao);
            return httpDnsDao;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/httpdns/HttpDnsDao$b", "Lcom/oplus/aiunit/vision/ar9;", "Lcom/heytap/baselib/database/ITapDatabase;", "db", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/baselib/database/ITapDatabase;)Z", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    public static final class b implements ar9 {
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public b(String str, String str2) {
            this.b = str;
            this.c = str2;
        }

        @Override // com.oplus.aiunit.vision.ar9
        public boolean a(@NotNull ITapDatabase db) {
            int iB;
            Intrinsics.checkNotNullParameter(db, "db");
            if (y85.c(this.b).length() == 0) {
                iB = db.b("host = '" + this.c + '\'', DomainUnitEntity.class);
            } else {
                iB = db.b("host='" + this.c + "' and aug='" + this.b + '\'', DomainUnitEntity.class);
            }
            n2b n2bVar = HttpDnsDao.this.logger;
            if (n2bVar == null) {
                return true;
            }
            n2b.b(n2bVar, "HttpDnsDao", "updateDnUnitSet del " + this.c + ": " + iB, null, null, 12, null);
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/httpdns/HttpDnsDao$c", "Lcom/oplus/aiunit/vision/ar9;", "Lcom/heytap/baselib/database/ITapDatabase;", "db", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/baselib/database/ITapDatabase;)Z", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    public static final class c implements ar9 {
        public final /* synthetic */ List a;

        public c(List list) {
            this.a = list;
        }

        @Override // com.oplus.aiunit.vision.ar9
        public boolean a(@NotNull ITapDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            for (IpInfo ipInfo : this.a) {
                db.b("host = '" + ipInfo.getHost() + "' AND carrier = '" + ipInfo.getCarrier() + "' AND dnsType = '" + ipInfo.getDnsType() + '\'', IpInfo.class);
            }
            db.e(this.a, ITapDatabase.InsertType.TYPE_INSERT_REPLACE_ON_CONFLICT);
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/httpdns/HttpDnsDao$d", "Lcom/oplus/aiunit/vision/ar9;", "Lcom/heytap/baselib/database/ITapDatabase;", "db", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/baselib/database/ITapDatabase;)Z", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    public static final class d implements ar9 {
        public final /* synthetic */ AddressInfo a;

        public d(AddressInfo addressInfo) {
            this.a = addressInfo;
        }

        @Override // com.oplus.aiunit.vision.ar9
        public boolean a(@NotNull ITapDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.b("host = '" + this.a.getHost() + "' AND carrier = '" + this.a.getCarrier() + "' AND dnsType = '" + this.a.getDnsType() + '\'', AddressInfo.class);
            List<? extends Object> listListOf = CollectionsKt.listOf(this.a);
            ITapDatabase.InsertType insertType = ITapDatabase.InsertType.TYPE_INSERT_REPLACE_ON_CONFLICT;
            db.e(listListOf, insertType);
            db.b("host = '" + this.a.getHost() + "' AND carrier = '" + this.a.getCarrier() + "' AND dnsType = '" + this.a.getDnsType() + '\'', IpInfo.class);
            db.e(this.a.getIpList(), insertType);
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/httpdns/HttpDnsDao$e", "Lcom/oplus/aiunit/vision/ar9;", "Lcom/heytap/baselib/database/ITapDatabase;", "db", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/baselib/database/ITapDatabase;)Z", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    public static final class e implements ar9 {
        public final /* synthetic */ DomainUnitEntity b;
        public final /* synthetic */ String c;

        public e(DomainUnitEntity domainUnitEntity, String str) {
            this.b = domainUnitEntity;
            this.c = str;
        }

        @Override // com.oplus.aiunit.vision.ar9
        public boolean a(@NotNull ITapDatabase db) {
            int iB;
            Intrinsics.checkNotNullParameter(db, "db");
            if (y85.c(this.b.getAug()).length() == 0) {
                iB = db.b("host = '" + this.c + '\'', DomainUnitEntity.class);
            } else {
                iB = db.b("host='" + this.c + "' and aug='" + this.b.getAug() + '\'', DomainUnitEntity.class);
            }
            Long[] lArrE = db.e(CollectionsKt.listOf(this.b), ITapDatabase.InsertType.TYPE_INSERT_REPLACE_ON_CONFLICT);
            n2b n2bVar = HttpDnsDao.this.logger;
            if (n2bVar == null) {
                return true;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("updateDnUnitSet del ");
            sb.append(this.b);
            sb.append(": ");
            sb.append(iB);
            sb.append(" and insertRet:");
            sb.append(lArrE != null ? (Long) ArraysKt.firstOrNull(lArrE) : null);
            n2b.b(n2bVar, "HttpDnsDao", sb.toString(), null, null, 12, null);
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/httpdns/HttpDnsDao$f", "Lcom/oplus/aiunit/vision/ar9;", "Lcom/heytap/baselib/database/ITapDatabase;", "db", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/baselib/database/ITapDatabase;)Z", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    public static final class f implements ar9 {
        public final /* synthetic */ String a;
        public final /* synthetic */ List b;
        public final /* synthetic */ String c;

        public f(String str, List list, String str2) {
            this.a = str;
            this.b = list;
            this.c = str2;
        }

        @Override // com.oplus.aiunit.vision.ar9
        public boolean a(@NotNull ITapDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.b("presetHost = '" + this.a + '\'', ServerHostInfo.class);
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                ((ServerHostInfo) it.next()).setCarrier(y85.c(this.c));
            }
            db.e(this.b, ITapDatabase.InsertType.TYPE_INSERT_REPLACE_ON_CONFLICT);
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/httpdns/HttpDnsDao$g", "Lcom/oplus/aiunit/vision/ar9;", "Lcom/heytap/baselib/database/ITapDatabase;", "db", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/baselib/database/ITapDatabase;)Z", "httpdns_release"}, k = 1, mv = {1, 4, 0})
    public static final class g implements ar9 {
        public final /* synthetic */ List a;

        public g(List list) {
            this.a = list;
        }

        @Override // com.oplus.aiunit.vision.ar9
        public boolean a(@NotNull ITapDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.b("", DomainWhiteEntity.class);
            db.e(this.a, ITapDatabase.InsertType.TYPE_INSERT_REPLACE_ON_CONFLICT);
            return true;
        }
    }

    public HttpDnsDao(Context context, n2b n2bVar, String str) {
        this.context = context;
        this.logger = n2bVar;
        this.processFlag = str;
        this.dbName = LazyKt.lazy(new Function0<String>() { // from class: com.heytap.httpdns.HttpDnsDao$dbName$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                String str2 = this.this$0.processFlag;
                if (str2 == null || str2.length() == 0) {
                    return "net_okhttp_v3.db";
                }
                return "net_okhttp_v3_" + this.this$0.processFlag + ".db";
            }
        });
        this.database = LazyKt.lazy(new Function0<TapDatabase>() { // from class: com.heytap.httpdns.HttpDnsDao$database$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final TapDatabase invoke() {
                return new TapDatabase(this.this$0.getContext(), new z65(this.this$0.i(), 1, new Class[]{DomainUnitEntity.class, DomainWhiteEntity.class, ServerHostInfo.class, IpInfo.class, DomainUnitEntity.class, AddressInfo.class}));
            }
        });
    }

    public final void f(@NotNull String host, @NotNull String aug) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(aug, "aug");
        try {
            h().i(new b(aug, host));
        } catch (Exception unused) {
            n2b n2bVar = this.logger;
            if (n2bVar != null) {
                n2b.l(n2bVar, "HttpDnsDao", "clearDnUnitSet sqlite error", null, null, 12, null);
            }
        }
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final TapDatabase h() {
        return (TapDatabase) this.database.getValue();
    }

    public final String i() {
        return (String) this.dbName.getValue();
    }

    @NotNull
    public final List<DomainUnitEntity> j(@NotNull String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        try {
            List<DomainUnitEntity> listA = h().a(new s5f(false, null, "host = ?", new String[]{host}, null, null, null, null, 243, null), DomainUnitEntity.class);
            return listA != null ? listA : CollectionsKt.emptyList();
        } catch (Exception unused) {
            n2b n2bVar = this.logger;
            if (n2bVar != null) {
                n2b.l(n2bVar, "HttpDnsDao", "getDnUnitSet sqlite error", null, null, 12, null);
            }
            return CollectionsKt.emptyList();
        }
    }

    @NotNull
    public final List<DomainWhiteEntity> k() {
        try {
            List<DomainWhiteEntity> listA = h().a(new s5f(false, null, null, null, null, null, null, null, 255, null), DomainWhiteEntity.class);
            return listA != null ? listA : CollectionsKt.emptyList();
        } catch (Exception unused) {
            n2b n2bVar = this.logger;
            if (n2bVar != null) {
                n2b.l(n2bVar, "HttpDnsDao", "getWhiteDomainList sqlite error", null, null, 12, null);
            }
            return CollectionsKt.emptyList();
        }
    }

    public final void l(@NotNull List<IpInfo> ipList) {
        Intrinsics.checkNotNullParameter(ipList, "ipList");
        try {
            h().i(new c(ipList));
        } catch (Exception unused) {
            n2b n2bVar = this.logger;
            if (n2bVar != null) {
                n2b.l(n2bVar, "HttpDnsDao", "insertOrReplaceIpInfo sqlite error", null, null, 12, null);
            }
        }
    }

    @Nullable
    public final AddressInfo m(@NotNull String host, @NotNull DnsType dnsType, @NotNull String carrier) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(dnsType, "dnsType");
        Intrinsics.checkNotNullParameter(carrier, "carrier");
        try {
            List listA = h().a(new s5f(false, null, "host = ? AND dnsType = ? AND carrier = ?", new String[]{host, String.valueOf(dnsType.getValue()), carrier}, null, null, null, null, 243, null), AddressInfo.class);
            AddressInfo addressInfo = listA != null ? (AddressInfo) CollectionsKt.firstOrNull(listA) : null;
            List<IpInfo> listO = o(host, dnsType, carrier);
            if (addressInfo != null) {
                CopyOnWriteArrayList<IpInfo> ipList = addressInfo.getIpList();
                if (listO != null) {
                    ipList.clear();
                    ipList.addAll(listO);
                }
            }
            return addressInfo;
        } catch (Exception unused) {
            n2b n2bVar = this.logger;
            if (n2bVar != null) {
                n2b.l(n2bVar, "HttpDnsDao", "queryAddressInfoList sqlite error", null, null, 12, null);
            }
            return null;
        }
    }

    @NotNull
    public final Map<String, List<IpInfo>> n(@NotNull DnsType dnsType) {
        Intrinsics.checkNotNullParameter(dnsType, "dnsType");
        try {
            List listA = h().a(new s5f(false, null, "dnsType = ?", new String[]{String.valueOf(dnsType.getValue())}, null, null, null, null, 243, null), IpInfo.class);
            if (listA == null) {
                return MapsKt.emptyMap();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : listA) {
                IpInfo ipInfo = (IpInfo) obj;
                String str = ipInfo.getHost() + ipInfo.getCarrier();
                Object arrayList = linkedHashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(str, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            return linkedHashMap;
        } catch (Exception unused) {
            n2b n2bVar = this.logger;
            if (n2bVar != null) {
                n2b.l(n2bVar, "HttpDnsDao", "queryIpInfoByType sqlite error", null, null, 12, null);
            }
            return MapsKt.emptyMap();
        }
    }

    @Nullable
    public final List<IpInfo> o(@NotNull String host, @NotNull DnsType dnsType, @NotNull String carrier) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(dnsType, "dnsType");
        Intrinsics.checkNotNullParameter(carrier, "carrier");
        try {
            return h().a(new s5f(false, null, "host = ? AND dnsType = ? AND carrier = ?", new String[]{host, String.valueOf(dnsType.getValue()), carrier}, null, null, null, null, 243, null), IpInfo.class);
        } catch (Exception unused) {
            n2b n2bVar = this.logger;
            if (n2bVar == null) {
                return null;
            }
            n2b.l(n2bVar, "HttpDnsDao", "queryIpInfoList sqlite error", null, null, 12, null);
            return null;
        }
    }

    @Nullable
    public final List<ServerHostInfo> p() {
        try {
            return h().a(new s5f(false, null, null, null, null, null, null, null, 255, null), ServerHostInfo.class);
        } catch (Exception unused) {
            n2b n2bVar = this.logger;
            if (n2bVar == null) {
                return null;
            }
            n2b.l(n2bVar, "HttpDnsDao", "queryServerHostList sqlite error", null, null, 12, null);
            return null;
        }
    }

    @Nullable
    public final List<ServerHostInfo> q(@NotNull String host) {
        Intrinsics.checkNotNullParameter(host, "host");
        try {
            return h().a(new s5f(false, null, "presetHost = ?", new String[]{host}, null, null, null, null, 243, null), ServerHostInfo.class);
        } catch (Exception unused) {
            n2b n2bVar = this.logger;
            if (n2bVar == null) {
                return null;
            }
            n2b.l(n2bVar, "HttpDnsDao", "queryServerListByHost sqlite error", null, null, 12, null);
            return null;
        }
    }

    public final void r(@NotNull AddressInfo addressInfo) {
        Intrinsics.checkNotNullParameter(addressInfo, "addressInfo");
        try {
            h().i(new d(addressInfo));
        } catch (Exception unused) {
            n2b n2bVar = this.logger;
            if (n2bVar != null) {
                n2b.l(n2bVar, "HttpDnsDao", "updateAddressInfos sqlite error", null, null, 12, null);
            }
        }
    }

    public final void s(@NotNull DomainUnitEntity setInfo) {
        Intrinsics.checkNotNullParameter(setInfo, "setInfo");
        try {
            h().i(new e(setInfo, setInfo.getHost()));
        } catch (Exception unused) {
            n2b n2bVar = this.logger;
            if (n2bVar != null) {
                n2b.l(n2bVar, "HttpDnsDao", "updateDnUnitSet sqlite error", null, null, 12, null);
            }
        }
    }

    public final void t(@NotNull String presetHost, @Nullable String carrier, @NotNull List<ServerHostInfo> list) {
        Intrinsics.checkNotNullParameter(presetHost, "presetHost");
        Intrinsics.checkNotNullParameter(list, "list");
        try {
            h().i(new f(presetHost, list, carrier));
        } catch (Exception unused) {
            n2b n2bVar = this.logger;
            if (n2bVar != null) {
                n2b.l(n2bVar, "HttpDnsDao", "updateServerHostList sqlite error", null, null, 12, null);
            }
        }
    }

    public final void u(@NotNull List<DomainWhiteEntity> dnList) {
        Intrinsics.checkNotNullParameter(dnList, "dnList");
        try {
            h().i(new g(dnList));
        } catch (Exception unused) {
            n2b n2bVar = this.logger;
            if (n2bVar != null) {
                n2b.l(n2bVar, "HttpDnsDao", "updateWhiteDomainList sqlite error", null, null, 12, null);
            }
        }
    }

    public /* synthetic */ HttpDnsDao(Context context, n2b n2bVar, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, n2bVar, str);
    }
}
