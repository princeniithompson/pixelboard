package com.akshaykadam.pixelboard.extension.updater;

public final class PixelBoardUpdateManager$Status extends Enum {
    private static final PixelBoardUpdateManager$Status[] $VALUES;
    public static final PixelBoardUpdateManager$Status CHECKING;
    public static final PixelBoardUpdateManager$Status DOWNLOADING;
    public static final PixelBoardUpdateManager$Status DOWNLOAD_COMPLETED;
    public static final PixelBoardUpdateManager$Status ERROR;
    public static final PixelBoardUpdateManager$Status IDLE;
    public static final PixelBoardUpdateManager$Status UPDATE_AVAILABLE;
    public static final PixelBoardUpdateManager$Status UP_TO_DATE;

    private static PixelBoardUpdateManager$Status[] $values() {
        return v0;
    }

    static <clinit>() {
        new PixelBoardUpdateManager$Status("IDLE", 0);
        IDLE = new PixelBoardUpdateManager$Status(..);
        new PixelBoardUpdateManager$Status("CHECKING", 1);
        CHECKING = new PixelBoardUpdateManager$Status(..);
        new PixelBoardUpdateManager$Status("UPDATE_AVAILABLE", 2);
        UPDATE_AVAILABLE = new PixelBoardUpdateManager$Status(..);
        new PixelBoardUpdateManager$Status("UP_TO_DATE", 3);
        UP_TO_DATE = new PixelBoardUpdateManager$Status(..);
        new PixelBoardUpdateManager$Status("DOWNLOADING", 4);
        DOWNLOADING = new PixelBoardUpdateManager$Status(..);
        new PixelBoardUpdateManager$Status("DOWNLOAD_COMPLETED", 5);
        DOWNLOAD_COMPLETED = new PixelBoardUpdateManager$Status(..);
        new PixelBoardUpdateManager$Status("ERROR", 6);
        ERROR = new PixelBoardUpdateManager$Status(..);
        PixelBoardUpdateManager$Status.$values();
        $VALUES = PixelBoardUpdateManager$Status.$values(..);
        return;
    }

    private PixelBoardUpdateManager$Status(String p0, int p1) {
        new Enum(p0, p1);
        return;
    }

    public static PixelBoardUpdateManager$Status valueOf(String p0) {
        Enum.valueOf(PixelBoardUpdateManager$Status.class, p0);
        return Enum.valueOf(..);
    }

    public static PixelBoardUpdateManager$Status[] values() {
        PixelBoardUpdateManager$Status[].clone();
        return PixelBoardUpdateManager$Status[].clone(..);
    }

}
