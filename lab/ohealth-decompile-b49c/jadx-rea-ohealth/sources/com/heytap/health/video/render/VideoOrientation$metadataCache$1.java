package com.heytap.health.video.render;

import com.heytap.health.video.render.VideoOrientation;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010'\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J%\u0010\u0007\u001a\u00020\u00062\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/video/render/VideoOrientation$metadataCache$1", "Ljava/util/LinkedHashMap;", "Lcom/heytap/health/video/render/VideoOrientation$a;", "Lcom/heytap/health/video/render/VideoOrientation$b;", "", "eldest", "", "removeEldestEntry", "(Ljava/util/Map$Entry;)Z", "lib_video_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class VideoOrientation$metadataCache$1 extends LinkedHashMap<VideoOrientation.MetadataCacheKey, VideoOrientation.StoredVideoMeta> {
    public VideoOrientation$metadataCache$1() {
        super(8, 0.75f, true);
    }

    public /* bridge */ boolean containsKey(VideoOrientation.MetadataCacheKey aVar) {
        return super.containsKey((Object) aVar);
    }

    public /* bridge */ boolean containsValue(VideoOrientation.StoredVideoMeta bVar) {
        return super.containsValue((Object) bVar);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<VideoOrientation.MetadataCacheKey, VideoOrientation.StoredVideoMeta>> entrySet() {
        return getEntries();
    }

    public /* bridge */ VideoOrientation.StoredVideoMeta get(VideoOrientation.MetadataCacheKey aVar) {
        return (VideoOrientation.StoredVideoMeta) super.get((Object) aVar);
    }

    public /* bridge */ Set<Map.Entry<VideoOrientation.MetadataCacheKey, VideoOrientation.StoredVideoMeta>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<VideoOrientation.MetadataCacheKey> getKeys() {
        return super.keySet();
    }

    public /* bridge */ VideoOrientation.StoredVideoMeta getOrDefault(VideoOrientation.MetadataCacheKey aVar, VideoOrientation.StoredVideoMeta bVar) {
        return (VideoOrientation.StoredVideoMeta) super.getOrDefault((Object) aVar, (VideoOrientation.MetadataCacheKey) bVar);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<VideoOrientation.StoredVideoMeta> getValues() {
        return super.values();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<VideoOrientation.MetadataCacheKey> keySet() {
        return getKeys();
    }

    public /* bridge */ VideoOrientation.StoredVideoMeta remove(VideoOrientation.MetadataCacheKey aVar) {
        return (VideoOrientation.StoredVideoMeta) super.remove((Object) aVar);
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map.Entry<VideoOrientation.MetadataCacheKey, VideoOrientation.StoredVideoMeta> eldest) {
        return size() > 8;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<VideoOrientation.StoredVideoMeta> values() {
        return getValues();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof VideoOrientation.MetadataCacheKey) {
            return containsKey((VideoOrientation.MetadataCacheKey) obj);
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof VideoOrientation.StoredVideoMeta) {
            return containsValue((VideoOrientation.StoredVideoMeta) obj);
        }
        return false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ VideoOrientation.StoredVideoMeta get(Object obj) {
        if (obj instanceof VideoOrientation.MetadataCacheKey) {
            return get((VideoOrientation.MetadataCacheKey) obj);
        }
        return null;
    }

    public final /* bridge */ VideoOrientation.StoredVideoMeta getOrDefault(Object obj, VideoOrientation.StoredVideoMeta bVar) {
        return !(obj instanceof VideoOrientation.MetadataCacheKey) ? bVar : getOrDefault((VideoOrientation.MetadataCacheKey) obj, bVar);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ VideoOrientation.StoredVideoMeta remove(Object obj) {
        if (obj instanceof VideoOrientation.MetadataCacheKey) {
            return remove((VideoOrientation.MetadataCacheKey) obj);
        }
        return null;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (obj instanceof VideoOrientation.MetadataCacheKey) {
            return get((VideoOrientation.MetadataCacheKey) obj);
        }
        return null;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof VideoOrientation.MetadataCacheKey) ? obj2 : getOrDefault((VideoOrientation.MetadataCacheKey) obj, (VideoOrientation.StoredVideoMeta) obj2);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (obj instanceof VideoOrientation.MetadataCacheKey) {
            return remove((VideoOrientation.MetadataCacheKey) obj);
        }
        return null;
    }

    public /* bridge */ boolean remove(VideoOrientation.MetadataCacheKey aVar, VideoOrientation.StoredVideoMeta bVar) {
        return super.remove((Object) aVar, (Object) bVar);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if ((obj instanceof VideoOrientation.MetadataCacheKey) && (obj2 instanceof VideoOrientation.StoredVideoMeta)) {
            return remove((VideoOrientation.MetadataCacheKey) obj, (VideoOrientation.StoredVideoMeta) obj2);
        }
        return false;
    }
}
