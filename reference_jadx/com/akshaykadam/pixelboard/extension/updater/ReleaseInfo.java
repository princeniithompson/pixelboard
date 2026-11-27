package com.akshaykadam.pixelboard.extension.updater;

import com.akshaykadam.pixelboard.extension.BuildConfig;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class ReleaseInfo implements Serializable {
    private static final long serialVersionUID = 1;
    private final String apkDownloadUrl;
    private final String apkFileName;
    private final long apkSizeBytes;
    private final String changelog;
    private final String htmlUrl;
    private final String publishedAt;
    private final String title;
    private final String version;

    public ReleaseInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j) {
        String str8 = BuildConfig.VERSION_NAME;
        this.version = str == null ? BuildConfig.VERSION_NAME : cleanVersion(str);
        this.title = str2 == null ? BuildConfig.VERSION_NAME : str2.trim();
        this.changelog = str3 == null ? BuildConfig.VERSION_NAME : str3.trim();
        this.publishedAt = str4 == null ? BuildConfig.VERSION_NAME : str4.trim();
        this.htmlUrl = str5 == null ? BuildConfig.VERSION_NAME : str5.trim();
        this.apkDownloadUrl = str6 == null ? BuildConfig.VERSION_NAME : str6.trim();
        this.apkFileName = str7 != null ? str7.trim() : str8;
        this.apkSizeBytes = j;
    }

    public String getVersion() {
        return this.version;
    }

    public String getTitle() {
        return this.title;
    }

    public String getChangelog() {
        return this.changelog;
    }

    public String getPublishedAt() {
        return this.publishedAt;
    }

    public String getHtmlUrl() {
        return this.htmlUrl;
    }

    public String getApkDownloadUrl() {
        return this.apkDownloadUrl;
    }

    public String getApkFileName() {
        if (!this.apkFileName.isEmpty()) {
            return this.apkFileName;
        }
        return "PixelBoard-" + this.version + ".apk";
    }

    public long getApkSizeBytes() {
        return this.apkSizeBytes;
    }

    public boolean hasApkAsset() {
        return (this.apkDownloadUrl == null || this.apkDownloadUrl.isEmpty()) ? false : true;
    }

    public boolean isNewerThan(String str) {
        return compareVersions(this.version, cleanVersion(str)) > 0;
    }

    public String getFormattedFileSize() {
        if (this.apkSizeBytes <= 0) {
            return BuildConfig.VERSION_NAME;
        }
        double d = this.apkSizeBytes / 1048576.0d;
        if (d >= 1.0d) {
            return String.format(Locale.US, "%.1f MB", Double.valueOf(d));
        }
        return String.format(Locale.US, "%.0f KB", Double.valueOf(this.apkSizeBytes / 1024.0d));
    }

    public String getFormattedDate() {
        if (this.publishedAt == null || this.publishedAt.isEmpty()) {
            return BuildConfig.VERSION_NAME;
        }
        try {
            Date parse = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US).parse(this.publishedAt);
            if (parse != null) {
                return new SimpleDateFormat("MMM d, yyyy", Locale.getDefault()).format(parse);
            }
        } catch (ParseException e) {
            try {
                if (this.publishedAt.length() >= 10) {
                    return this.publishedAt.substring(0, 10);
                }
            } catch (Throwable th) {
            }
        }
        return this.publishedAt;
    }

    public static class Highlight {
        private final String description;
        private final String title;

        public Highlight(String str, String str2) {
            this.title = str != null ? str.trim() : BuildConfig.VERSION_NAME;
            this.description = str2 != null ? str2.trim() : null;
        }

        public String getTitle() {
            return this.title;
        }

        public String getDescription() {
            return this.description;
        }

        public boolean hasDescription() {
            return (this.description == null || this.description.isEmpty()) ? false : true;
        }
    }

    public List<Highlight> getParsedHighlights() {
        String trim;
        ArrayList arrayList = new ArrayList();
        if (this.changelog == null || this.changelog.isEmpty()) {
            return arrayList;
        }
        for (String str : this.changelog.split("\n")) {
            if (!str.startsWith("  ") && !str.startsWith("\t")) {
                String trim2 = str.trim();
                if (!trim2.isEmpty() && !trim2.startsWith("#") && !trim2.startsWith("<") && !trim2.startsWith("![") && !trim2.equals("---") && !trim2.equals("***") && !trim2.equals("___") && (trim2.startsWith("- ") || trim2.startsWith("* ") || trim2.startsWith("• "))) {
                    String replaceAll = trim2.substring(2).trim().replaceAll("\\[([^\\]]+)\\]\\([^\\)]+\\)", "$1").replace("`", BuildConfig.VERSION_NAME).replaceAll("(?<!\\w)_(.+?)_(?!\\w)", "$1");
                    if (!replaceAll.isEmpty()) {
                        String str2 = null;
                        if (replaceAll.startsWith("**")) {
                            int indexOf = replaceAll.indexOf("**", 2);
                            if (indexOf > 2) {
                                trim = replaceAll.substring(2, indexOf).trim();
                                String trim3 = replaceAll.substring(indexOf + 2).trim();
                                if (trim3.startsWith(":")) {
                                    trim3 = trim3.substring(1).trim();
                                }
                                String replace = trim3.replace("**", BuildConfig.VERSION_NAME);
                                if (!replace.isEmpty()) {
                                    str2 = replace;
                                }
                            } else {
                                trim = replaceAll.replace("**", BuildConfig.VERSION_NAME).trim();
                            }
                        } else if (replaceAll.contains(": ") && !replaceAll.startsWith("http")) {
                            int indexOf2 = replaceAll.indexOf(": ");
                            trim = replaceAll.substring(0, indexOf2).replace("**", BuildConfig.VERSION_NAME).trim();
                            str2 = replaceAll.substring(indexOf2 + 2).replace("**", BuildConfig.VERSION_NAME).trim();
                        } else {
                            trim = replaceAll.replace("**", BuildConfig.VERSION_NAME).trim();
                        }
                        if ((!trim.endsWith(":") || (str2 != null && !str2.isEmpty())) && !trim.isEmpty()) {
                            arrayList.add(new Highlight(trim, str2));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public List<String> getChangelogHighlights() {
        ArrayList arrayList = new ArrayList();
        for (Highlight highlight : getParsedHighlights()) {
            if (highlight.hasDescription()) {
                arrayList.add(highlight.getTitle() + ": " + highlight.getDescription());
            } else {
                arrayList.add(highlight.getTitle());
            }
        }
        return arrayList;
    }

    public static String cleanVersion(String str) {
        if (str == null) {
            return BuildConfig.VERSION_NAME;
        }
        String trim = str.trim();
        if (trim.startsWith("v") || trim.startsWith("V")) {
            return trim.substring(1).trim();
        }
        return trim;
    }

    public static int compareVersions(String str, String str2) {
        int i;
        int i2;
        String cleanVersion = cleanVersion(str);
        String cleanVersion2 = cleanVersion(str2);
        String[] split = cleanVersion.split("[.-]");
        String[] split2 = cleanVersion2.split("[.-]");
        int max = Math.max(split.length, split2.length);
        for (int i3 = 0; i3 < max; i3++) {
            if (i3 >= split.length) {
                i = 0;
            } else {
                i = parseIntegerSegment(split[i3]);
            }
            if (i3 >= split2.length) {
                i2 = 0;
            } else {
                i2 = parseIntegerSegment(split2[i3]);
            }
            if (i != i2) {
                return Integer.compare(i, i2);
            }
        }
        return 0;
    }

    private static int parseIntegerSegment(String str) {
        if (str == null || str.isEmpty()) {
            return 0;
        }
        StringBuilder sb = new StringBuilder();
        for (char c : str.toCharArray()) {
            if (!Character.isDigit(c)) {
                break;
            }
            sb.append(c);
        }
        if (sb.length() == 0) {
            return 0;
        }
        try {
            return Integer.parseInt(sb.toString());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
