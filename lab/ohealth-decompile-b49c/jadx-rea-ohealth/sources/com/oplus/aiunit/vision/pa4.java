package com.oplus.aiunit.vision;

import android.util.Base64;
import android.util.JsonReader;
import androidx.annotation.NonNull;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public class pa4 {
    public static final yx4 a = new ria().j(com.google.firebase.crashlytics.internal.model.a.a).k(true).i();

    public interface a<T> {
        T a(@NonNull JsonReader jsonReader) throws IOException;
    }

    @NonNull
    public static CrashlyticsReport.e.d.f A(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.f.a aVarA = CrashlyticsReport.e.d.f.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("assignments")) {
                aVarA.b(n(jsonReader, new a() { // from class: com.oplus.aiunit.vision.la4
                    @Override // com.oplus.aiunit.vision.pa4.a
                    public final Object a(JsonReader jsonReader2) {
                        return pa4.z(jsonReader2);
                    }
                }));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    @NonNull
    public static CrashlyticsReport.e.d.a.b.AbstractC0236d B(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.a.b.AbstractC0236d.AbstractC0237a abstractC0237aA = CrashlyticsReport.e.d.a.b.AbstractC0236d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "address":
                    abstractC0237aA.b(jsonReader.nextLong());
                    break;
                case "code":
                    abstractC0237aA.c(jsonReader.nextString());
                    break;
                case "name":
                    abstractC0237aA.d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0237aA.a();
    }

    @NonNull
    public static CrashlyticsReport.e.d.a.b.AbstractC0238e C(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0239a abstractC0239aA = CrashlyticsReport.e.d.a.b.AbstractC0238e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    abstractC0239aA.b(n(jsonReader, new oa4()));
                    break;
                case "name":
                    abstractC0239aA.d(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0239aA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0239aA.a();
    }

    @NonNull
    public static CrashlyticsReport.d.b D(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.d.b.a aVarA = CrashlyticsReport.d.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("filename")) {
                aVarA.c(jsonReader.nextString());
            } else if (strNextName.equals("contents")) {
                aVarA.b(Base64.decode(jsonReader.nextString(), 2));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    @NonNull
    public static CrashlyticsReport.d E(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.d.a aVarA = CrashlyticsReport.d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("files")) {
                aVarA.b(n(jsonReader, new a() { // from class: com.oplus.aiunit.vision.ka4
                    @Override // com.oplus.aiunit.vision.pa4.a
                    public final Object a(JsonReader jsonReader2) {
                        return pa4.D(jsonReader2);
                    }
                }));
            } else if (strNextName.equals("orgId")) {
                aVarA.c(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    @NonNull
    public static CrashlyticsReport.e.AbstractC0245e F(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.AbstractC0245e.a aVarA = CrashlyticsReport.e.AbstractC0245e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildVersion":
                    aVarA.b(jsonReader.nextString());
                    break;
                case "jailbroken":
                    aVarA.c(jsonReader.nextBoolean());
                    break;
                case "version":
                    aVarA.e(jsonReader.nextString());
                    break;
                case "platform":
                    aVarA.d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    @NonNull
    public static CrashlyticsReport.e.d.a.c G(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.a.c.AbstractC0242a abstractC0242aA = CrashlyticsReport.e.d.a.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "pid":
                    abstractC0242aA.d(jsonReader.nextInt());
                    break;
                case "processName":
                    abstractC0242aA.e(jsonReader.nextString());
                    break;
                case "defaultProcess":
                    abstractC0242aA.b(jsonReader.nextBoolean());
                    break;
                case "importance":
                    abstractC0242aA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0242aA.a();
    }

    @NonNull
    public static CrashlyticsReport H(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.b bVarB = CrashlyticsReport.b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "ndkPayload":
                    bVarB.j(E(jsonReader));
                    break;
                case "sdkVersion":
                    bVarB.l(jsonReader.nextString());
                    break;
                case "appQualitySessionId":
                    bVarB.c(jsonReader.nextString());
                    break;
                case "appExitInfo":
                    bVarB.b(m(jsonReader));
                    break;
                case "buildVersion":
                    bVarB.d(jsonReader.nextString());
                    break;
                case "firebaseAuthenticationToken":
                    bVarB.f(jsonReader.nextString());
                    break;
                case "gmpAppId":
                    bVarB.h(jsonReader.nextString());
                    break;
                case "installationUuid":
                    bVarB.i(jsonReader.nextString());
                    break;
                case "firebaseInstallationId":
                    bVarB.g(jsonReader.nextString());
                    break;
                case "platform":
                    bVarB.k(jsonReader.nextInt());
                    break;
                case "displayVersion":
                    bVarB.e(jsonReader.nextString());
                    break;
                case "session":
                    bVarB.m(J(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarB.a();
    }

    @NonNull
    public static CrashlyticsReport.e.d.AbstractC0244e.b I(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.AbstractC0244e.b.a aVarA = CrashlyticsReport.e.d.AbstractC0244e.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("variantId")) {
                aVarA.c(jsonReader.nextString());
            } else if (strNextName.equals("rolloutId")) {
                aVarA.b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    @NonNull
    public static CrashlyticsReport.e J(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.b bVarA = CrashlyticsReport.e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "startedAt":
                    bVarA.m(jsonReader.nextLong());
                    break;
                case "appQualitySessionId":
                    bVarA.c(jsonReader.nextString());
                    break;
                case "identifier":
                    bVarA.k(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "endedAt":
                    bVarA.f(Long.valueOf(jsonReader.nextLong()));
                    break;
                case "device":
                    bVarA.e(q(jsonReader));
                    break;
                case "events":
                    bVarA.g(n(jsonReader, new a() { // from class: com.oplus.aiunit.vision.ja4
                        @Override // com.oplus.aiunit.vision.pa4.a
                        public final Object a(JsonReader jsonReader2) {
                            return pa4.r(jsonReader2);
                        }
                    }));
                    break;
                case "os":
                    bVarA.l(F(jsonReader));
                    break;
                case "app":
                    bVarA.b(l(jsonReader));
                    break;
                case "user":
                    bVarA.n(K(jsonReader));
                    break;
                case "generator":
                    bVarA.h(jsonReader.nextString());
                    break;
                case "crashed":
                    bVarA.d(jsonReader.nextBoolean());
                    break;
                case "generatorType":
                    bVarA.i(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarA.a();
    }

    @NonNull
    public static CrashlyticsReport.e.f K(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.f.a aVarA = CrashlyticsReport.e.f.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.nextName().equals("identifier")) {
                aVarA.b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    @NonNull
    public static CrashlyticsReport.e.a l(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.a.AbstractC0230a abstractC0230aA = CrashlyticsReport.e.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "identifier":
                    abstractC0230aA.e(jsonReader.nextString());
                    break;
                case "developmentPlatform":
                    abstractC0230aA.b(jsonReader.nextString());
                    break;
                case "developmentPlatformVersion":
                    abstractC0230aA.c(jsonReader.nextString());
                    break;
                case "version":
                    abstractC0230aA.g(jsonReader.nextString());
                    break;
                case "installationUuid":
                    abstractC0230aA.f(jsonReader.nextString());
                    break;
                case "displayVersion":
                    abstractC0230aA.d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0230aA.a();
    }

    @NonNull
    public static CrashlyticsReport.a m(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.a.b bVarA = CrashlyticsReport.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildIdMappingForArch":
                    bVarA.b(n(jsonReader, new a() { // from class: com.oplus.aiunit.vision.ga4
                        @Override // com.oplus.aiunit.vision.pa4.a
                        public final Object a(JsonReader jsonReader2) {
                            return pa4.o(jsonReader2);
                        }
                    }));
                    break;
                case "pid":
                    bVarA.d(jsonReader.nextInt());
                    break;
                case "pss":
                    bVarA.f(jsonReader.nextLong());
                    break;
                case "rss":
                    bVarA.h(jsonReader.nextLong());
                    break;
                case "timestamp":
                    bVarA.i(jsonReader.nextLong());
                    break;
                case "processName":
                    bVarA.e(jsonReader.nextString());
                    break;
                case "reasonCode":
                    bVarA.g(jsonReader.nextInt());
                    break;
                case "traceFile":
                    bVarA.j(jsonReader.nextString());
                    break;
                case "importance":
                    bVarA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarA.a();
    }

    @NonNull
    public static <T> List<T> n(@NonNull JsonReader jsonReader, @NonNull a<T> aVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(aVar.a(jsonReader));
        }
        jsonReader.endArray();
        return Collections.unmodifiableList(arrayList);
    }

    @NonNull
    public static CrashlyticsReport.a.AbstractC0228a o(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.a.AbstractC0228a.AbstractC0229a abstractC0229aA = CrashlyticsReport.a.AbstractC0228a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "libraryName":
                    abstractC0229aA.d(jsonReader.nextString());
                    break;
                case "arch":
                    abstractC0229aA.b(jsonReader.nextString());
                    break;
                case "buildId":
                    abstractC0229aA.c(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0229aA.a();
    }

    @NonNull
    public static CrashlyticsReport.c p(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.c.a aVarA = CrashlyticsReport.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("key")) {
                aVarA.b(jsonReader.nextString());
            } else if (strNextName.equals("value")) {
                aVarA.c(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    @NonNull
    public static CrashlyticsReport.e.c q(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.c.a aVarA = CrashlyticsReport.e.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "simulator":
                    aVarA.i(jsonReader.nextBoolean());
                    break;
                case "manufacturer":
                    aVarA.e(jsonReader.nextString());
                    break;
                case "ram":
                    aVarA.h(jsonReader.nextLong());
                    break;
                case "arch":
                    aVarA.b(jsonReader.nextInt());
                    break;
                case "diskSpace":
                    aVarA.d(jsonReader.nextLong());
                    break;
                case "cores":
                    aVarA.c(jsonReader.nextInt());
                    break;
                case "model":
                    aVarA.f(jsonReader.nextString());
                    break;
                case "state":
                    aVarA.j(jsonReader.nextInt());
                    break;
                case "modelClass":
                    aVarA.g(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    @NonNull
    public static CrashlyticsReport.e.d r(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.b bVarA = CrashlyticsReport.e.d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "device":
                    bVarA.c(u(jsonReader));
                    break;
                case "rollouts":
                    bVarA.e(A(jsonReader));
                    break;
                case "app":
                    bVarA.b(s(jsonReader));
                    break;
                case "log":
                    bVarA.d(y(jsonReader));
                    break;
                case "type":
                    bVarA.g(jsonReader.nextString());
                    break;
                case "timestamp":
                    bVarA.f(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarA.a();
    }

    @NonNull
    public static CrashlyticsReport.e.d.a s(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.a.AbstractC0231a abstractC0231aA = CrashlyticsReport.e.d.a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "appProcessDetails":
                    abstractC0231aA.b(n(jsonReader, new a() { // from class: com.oplus.aiunit.vision.ia4
                        @Override // com.oplus.aiunit.vision.pa4.a
                        public final Object a(JsonReader jsonReader2) {
                            return pa4.G(jsonReader2);
                        }
                    }));
                    break;
                case "background":
                    abstractC0231aA.c(Boolean.valueOf(jsonReader.nextBoolean()));
                    break;
                case "execution":
                    abstractC0231aA.f(v(jsonReader));
                    break;
                case "internalKeys":
                    abstractC0231aA.g(n(jsonReader, new a() { // from class: com.oplus.aiunit.vision.ha4
                        @Override // com.oplus.aiunit.vision.pa4.a
                        public final Object a(JsonReader jsonReader2) {
                            return pa4.p(jsonReader2);
                        }
                    }));
                    break;
                case "customAttributes":
                    abstractC0231aA.e(n(jsonReader, new a() { // from class: com.oplus.aiunit.vision.ha4
                        @Override // com.oplus.aiunit.vision.pa4.a
                        public final Object a(JsonReader jsonReader2) {
                            return pa4.p(jsonReader2);
                        }
                    }));
                    break;
                case "uiOrientation":
                    abstractC0231aA.h(jsonReader.nextInt());
                    break;
                case "currentProcessDetails":
                    abstractC0231aA.d(G(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0231aA.a();
    }

    @NonNull
    public static CrashlyticsReport.e.d.a.b.AbstractC0232a t(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.a.b.AbstractC0232a.AbstractC0233a abstractC0233aA = CrashlyticsReport.e.d.a.b.AbstractC0232a.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "name":
                    abstractC0233aA.c(jsonReader.nextString());
                    break;
                case "size":
                    abstractC0233aA.d(jsonReader.nextLong());
                    break;
                case "uuid":
                    abstractC0233aA.f(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "baseAddress":
                    abstractC0233aA.b(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0233aA.a();
    }

    @NonNull
    public static CrashlyticsReport.e.d.c u(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.c.a aVarA = CrashlyticsReport.e.d.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "batteryLevel":
                    aVarA.b(Double.valueOf(jsonReader.nextDouble()));
                    break;
                case "batteryVelocity":
                    aVarA.c(jsonReader.nextInt());
                    break;
                case "orientation":
                    aVarA.e(jsonReader.nextInt());
                    break;
                case "diskUsed":
                    aVarA.d(jsonReader.nextLong());
                    break;
                case "ramUsed":
                    aVarA.g(jsonReader.nextLong());
                    break;
                case "proximityOn":
                    aVarA.f(jsonReader.nextBoolean());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    @NonNull
    public static CrashlyticsReport.e.d.a.b v(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.a.b.AbstractC0234b abstractC0234bA = CrashlyticsReport.e.d.a.b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "appExitInfo":
                    abstractC0234bA.b(m(jsonReader));
                    break;
                case "threads":
                    abstractC0234bA.f(n(jsonReader, new a() { // from class: com.oplus.aiunit.vision.ma4
                        @Override // com.oplus.aiunit.vision.pa4.a
                        public final Object a(JsonReader jsonReader2) {
                            return pa4.C(jsonReader2);
                        }
                    }));
                    break;
                case "signal":
                    abstractC0234bA.e(B(jsonReader));
                    break;
                case "binaries":
                    abstractC0234bA.c(n(jsonReader, new a() { // from class: com.oplus.aiunit.vision.na4
                        @Override // com.oplus.aiunit.vision.pa4.a
                        public final Object a(JsonReader jsonReader2) {
                            return pa4.t(jsonReader2);
                        }
                    }));
                    break;
                case "exception":
                    abstractC0234bA.d(w(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0234bA.a();
    }

    @NonNull
    public static CrashlyticsReport.e.d.a.b.c w(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.a.b.c.AbstractC0235a abstractC0235aA = CrashlyticsReport.e.d.a.b.c.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    abstractC0235aA.c(n(jsonReader, new oa4()));
                    break;
                case "reason":
                    abstractC0235aA.e(jsonReader.nextString());
                    break;
                case "type":
                    abstractC0235aA.f(jsonReader.nextString());
                    break;
                case "causedBy":
                    abstractC0235aA.b(w(jsonReader));
                    break;
                case "overflowCount":
                    abstractC0235aA.d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0235aA.a();
    }

    @NonNull
    public static CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b x(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b.AbstractC0241a abstractC0241aA = CrashlyticsReport.e.d.a.b.AbstractC0238e.AbstractC0240b.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "offset":
                    abstractC0241aA.d(jsonReader.nextLong());
                    break;
                case "symbol":
                    abstractC0241aA.f(jsonReader.nextString());
                    break;
                case "pc":
                    abstractC0241aA.e(jsonReader.nextLong());
                    break;
                case "file":
                    abstractC0241aA.b(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC0241aA.c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC0241aA.a();
    }

    @NonNull
    public static CrashlyticsReport.e.d.AbstractC0243d y(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.AbstractC0243d.a aVarA = CrashlyticsReport.e.d.AbstractC0243d.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.nextName().equals(DataCollection.CONTENT)) {
                aVarA.b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    @NonNull
    public static CrashlyticsReport.e.d.AbstractC0244e z(@NonNull JsonReader jsonReader) throws IOException {
        CrashlyticsReport.e.d.AbstractC0244e.a aVarA = CrashlyticsReport.e.d.AbstractC0244e.a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "parameterKey":
                    aVarA.b(jsonReader.nextString());
                    break;
                case "templateVersion":
                    aVarA.e(jsonReader.nextLong());
                    break;
                case "rolloutVariant":
                    aVarA.d(I(jsonReader));
                    break;
                case "parameterValue":
                    aVarA.c(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarA.a();
    }

    @NonNull
    public CrashlyticsReport L(@NonNull String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                CrashlyticsReport crashlyticsReportH = H(jsonReader);
                jsonReader.close();
                return crashlyticsReportH;
            } finally {
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    @NonNull
    public String M(@NonNull CrashlyticsReport crashlyticsReport) {
        return a.encode(crashlyticsReport);
    }

    @NonNull
    public CrashlyticsReport.e.d j(@NonNull String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                CrashlyticsReport.e.d dVarR = r(jsonReader);
                jsonReader.close();
                return dVarR;
            } finally {
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }

    @NonNull
    public String k(@NonNull CrashlyticsReport.e.d dVar) {
        return a.encode(dVar);
    }
}
