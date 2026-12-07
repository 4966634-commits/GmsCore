package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sports.map.model.TrackPoint;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/ki8;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "Lcom/heytap/sports/map/model/TrackPoint;", "points", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Ljava/util/List;)Ljava/lang/String;", "Ljava/io/File;", "b", "()Ljava/io/File;", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGps2Gpx.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Gps2Gpx.kt\ncom/heytap/sports/record/util/Gps2Gpx\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,123:1\n1869#2,2:124\n*S KotlinDebug\n*F\n+ 1 Gps2Gpx.kt\ncom/heytap/sports/record/util/Gps2Gpx\n*L\n78#1:124,2\n*E\n"})
/* loaded from: classes7.dex */
public final class ki8 {
    @NotNull
    public final String a(@NotNull Context context, @NotNull List<? extends TrackPoint> points) throws TransformerException, DOMException, IOException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(points, "points");
        if (points.isEmpty()) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        File file = new File(b(), points.get(0).getTimeStamp() + "track.gpx");
        Document documentNewDocument = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        Element elementCreateElement = documentNewDocument.createElement("gpx");
        elementCreateElement.setAttribute("creator", "Heytap Health");
        elementCreateElement.setAttribute("version", "1.1");
        documentNewDocument.appendChild(elementCreateElement);
        Element elementCreateElement2 = documentNewDocument.createElement("metadata");
        elementCreateElement.appendChild(elementCreateElement2);
        Element elementCreateElement3 = documentNewDocument.createElement("name");
        elementCreateElement3.setTextContent("Track");
        elementCreateElement2.appendChild(elementCreateElement3);
        Element elementCreateElement4 = documentNewDocument.createElement("extensions");
        elementCreateElement.appendChild(elementCreateElement4);
        Element elementCreateElement5 = documentNewDocument.createElement("time");
        elementCreateElement5.setTextContent(simpleDateFormat.format(new Date(points.get(0).getTimeStamp())));
        elementCreateElement4.appendChild(elementCreateElement5);
        Node nodeCreateElement = documentNewDocument.createElement("trk");
        elementCreateElement.appendChild(nodeCreateElement);
        Node nodeCreateElement2 = documentNewDocument.createElement("trkseg");
        nodeCreateElement.appendChild(nodeCreateElement2);
        for (TrackPoint trackPoint : points) {
            Element elementCreateElement6 = documentNewDocument.createElement("trkpt");
            elementCreateElement6.setAttribute("lat", String.valueOf(trackPoint.getLatitude()));
            elementCreateElement6.setAttribute("lon", String.valueOf(trackPoint.getLongitude()));
            nodeCreateElement2.appendChild(elementCreateElement6);
            Element elementCreateElement7 = documentNewDocument.createElement("time");
            elementCreateElement7.setTextContent(simpleDateFormat.format(new Date(trackPoint.getTimeStamp())));
            elementCreateElement6.appendChild(elementCreateElement7);
        }
        Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
        transformerNewTransformer.setOutputProperty("indent", "yes");
        transformerNewTransformer.setOutputProperty(uy6.a(jf8.a(), tg0.x), "2");
        transformerNewTransformer.transform(new DOMSource(documentNewDocument), new StreamResult(file));
        String canonicalPath = file.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath, "getCanonicalPath(...)");
        return canonicalPath;
    }

    public final File b() {
        if (ml0.p()) {
            File cacheDir = jf8.a().getCacheDir();
            Intrinsics.checkNotNullExpressionValue(cacheDir, "getCacheDir(...)");
            return cacheDir;
        }
        String str = tg0.z;
        f2b.c("Gps2Gpx", "getTestDocumentsFile path is " + str);
        return new File(uy6.a(jf8.a(), str));
    }
}
