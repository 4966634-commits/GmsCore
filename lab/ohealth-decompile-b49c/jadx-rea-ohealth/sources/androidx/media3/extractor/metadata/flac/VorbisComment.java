package androidx.media3.extractor.metadata.flac;

import androidx.annotation.Nullable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.UnstableApi;
import com.google.android.gms.internal.wear_companion.zzfjs;
import com.google.common.primitives.Ints;
import com.oplus.aiunit.vision.nn0;

@UnstableApi
@Deprecated
/* loaded from: classes5.dex */
public class VorbisComment implements Metadata.Entry {
    public final String key;
    public final String value;

    public VorbisComment(String str, String str2) {
        this.key = nn0.g(str);
        this.value = str2;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            VorbisComment vorbisComment = (VorbisComment) obj;
            if (this.key.equals(vorbisComment.key) && this.value.equals(vorbisComment.value)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.key.hashCode()) * 31) + this.value.hashCode();
    }

    @Override // androidx.media3.common.Metadata.Entry
    public void populateMediaMetadata(MediaMetadata.Builder builder) {
        String str = this.key;
        str.getClass();
        switch (str) {
            case "TOTALTRACKS":
                Integer numP = Ints.p(this.value);
                if (numP != null) {
                    builder.setTotalTrackCount(numP);
                    break;
                }
                break;
            case "TOTALDISCS":
                Integer numP2 = Ints.p(this.value);
                if (numP2 != null) {
                    builder.setTotalDiscCount(numP2);
                    break;
                }
                break;
            case "TRACKNUMBER":
                Integer numP3 = Ints.p(this.value);
                if (numP3 != null) {
                    builder.setTrackNumber(numP3);
                    break;
                }
                break;
            case "ALBUM":
                builder.setAlbumTitle(this.value);
                break;
            case "GENRE":
                builder.setGenre(this.value);
                break;
            case "TITLE":
                builder.setTitle(this.value);
                break;
            case "DESCRIPTION":
                builder.setDescription(this.value);
                break;
            case "DISCNUMBER":
                Integer numP4 = Ints.p(this.value);
                if (numP4 != null) {
                    builder.setDiscNumber(numP4);
                    break;
                }
                break;
            case "ALBUMARTIST":
                builder.setAlbumArtist(this.value);
                break;
            case "ARTIST":
                builder.setArtist(this.value);
                break;
        }
    }

    public String toString() {
        return "VC: " + this.key + zzfjs.zzaO + this.value;
    }
}
