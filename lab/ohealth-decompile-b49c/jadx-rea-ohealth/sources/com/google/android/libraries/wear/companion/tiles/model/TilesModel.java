package com.google.android.libraries.wear.companion.tiles.model;

import com.google.android.libraries.wear.common.annotations.PublicApi;
import com.google.android.libraries.wear.common.stream.ValueStream;
import com.google.android.libraries.wear.companion.tiles.Tile;
import com.google.android.libraries.wear.companion.tiles.TileType;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@PublicApi
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\b\bg\u0018\u00002\u00020\u0001:\u0001\u001eJ\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0005H&J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u000bH&J\u0018\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000eH&J\u0018\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0017H&R\u001e\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001e\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u001e\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0007R\u0018\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001fÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/wear/companion/tiles/model/TilesModel;", "", "allTileTypes", "Lcom/google/android/libraries/wear/common/stream/ValueStream;", "", "Lcom/google/android/libraries/wear/companion/tiles/TileType;", "getAllTileTypes", "()Lcom/google/android/libraries/wear/common/stream/ValueStream;", "availableTileTypes", "getAvailableTileTypes", "activeTiles", "Lcom/google/android/libraries/wear/companion/tiles/Tile;", "getActiveTiles", "maxNumTiles", "", "getMaxNumTiles", "canAddTileStatus", "Lcom/google/android/libraries/wear/companion/tiles/model/TilesModel$CanAddTileStatus;", "getCanAddTileStatus", "addTile", "", "tileType", "tileVendorMetadata", "", "removeTile", "tile", "moveTileToPosition", "position", "updateTileWithVendorMetadata", "vendorMetadata", "CanAddTileStatus", "java.com.google.android.libraries.wear.companion.tiles.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public interface TilesModel {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/wear/companion/tiles/model/TilesModel$CanAddTileStatus;", "", "<init>", "(Ljava/lang/String;I)V", "CAN_ADD_TILE", "UNINITIALIZED", "AT_MAX_ACTIVE_TILES", "NO_AVAILABLE_TILES", "UNKNOWN", "EXCEEDS_MAX_VENDOR_METADATA_SIZE", "java.com.google.android.libraries.wear.companion.tiles.model_model"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @PublicApi
    public static final class CanAddTileStatus {
        public static final CanAddTileStatus AT_MAX_ACTIVE_TILES;
        public static final CanAddTileStatus CAN_ADD_TILE;
        public static final CanAddTileStatus EXCEEDS_MAX_VENDOR_METADATA_SIZE;
        public static final CanAddTileStatus NO_AVAILABLE_TILES;
        public static final CanAddTileStatus UNINITIALIZED;
        public static final CanAddTileStatus UNKNOWN;
        private static final /* synthetic */ CanAddTileStatus[] zza;
        private static final /* synthetic */ EnumEntries zzb;

        static {
            CanAddTileStatus canAddTileStatus = new CanAddTileStatus("CAN_ADD_TILE", 0);
            CAN_ADD_TILE = canAddTileStatus;
            CanAddTileStatus canAddTileStatus2 = new CanAddTileStatus("UNINITIALIZED", 1);
            UNINITIALIZED = canAddTileStatus2;
            CanAddTileStatus canAddTileStatus3 = new CanAddTileStatus("AT_MAX_ACTIVE_TILES", 2);
            AT_MAX_ACTIVE_TILES = canAddTileStatus3;
            CanAddTileStatus canAddTileStatus4 = new CanAddTileStatus("NO_AVAILABLE_TILES", 3);
            NO_AVAILABLE_TILES = canAddTileStatus4;
            CanAddTileStatus canAddTileStatus5 = new CanAddTileStatus("UNKNOWN", 4);
            UNKNOWN = canAddTileStatus5;
            CanAddTileStatus canAddTileStatus6 = new CanAddTileStatus("EXCEEDS_MAX_VENDOR_METADATA_SIZE", 5);
            EXCEEDS_MAX_VENDOR_METADATA_SIZE = canAddTileStatus6;
            CanAddTileStatus[] canAddTileStatusArr = {canAddTileStatus, canAddTileStatus2, canAddTileStatus3, canAddTileStatus4, canAddTileStatus5, canAddTileStatus6};
            zza = canAddTileStatusArr;
            zzb = EnumEntriesKt.enumEntries(canAddTileStatusArr);
        }

        private CanAddTileStatus(String str, int i) {
        }

        public static EnumEntries<CanAddTileStatus> getEntries() {
            return zzb;
        }

        public static CanAddTileStatus valueOf(String str) {
            return (CanAddTileStatus) Enum.valueOf(CanAddTileStatus.class, str);
        }

        public static CanAddTileStatus[] values() {
            return (CanAddTileStatus[]) zza.clone();
        }
    }

    void addTile(TileType tileType);

    void addTile(TileType tileType, byte[] tileVendorMetadata);

    ValueStream<List<Tile>> getActiveTiles();

    ValueStream<List<TileType>> getAllTileTypes();

    ValueStream<List<TileType>> getAvailableTileTypes();

    ValueStream<CanAddTileStatus> getCanAddTileStatus();

    ValueStream<Integer> getMaxNumTiles();

    void moveTileToPosition(Tile tile, int position);

    void removeTile(Tile tile);

    void updateTileWithVendorMetadata(Tile tile, byte[] vendorMetadata);
}
