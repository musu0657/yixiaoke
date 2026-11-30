package com.musu.yixiaoke.model;

/**
 * 非遗项目实体。
 *
 * <p>当前数据由 {@code MainActivity} 内的示例数据提供（S5a 骨架阶段），
 * S5b 阶段改为从 SQLite 的 {@code project} 表读取，字段与表结构一一对应。</p>
 */
public class Project {

    /** 分类常量，同时用作筛选条件 */
    public static final String CATEGORY_ALL = "全部";
    public static final String CATEGORY_CRAFT = "传统技艺";
    public static final String CATEGORY_FINE_ART = "传统美术";
    public static final String CATEGORY_DRAMA = "传统戏剧";
    public static final String CATEGORY_FOLK = "民俗";

    /*priject表自增id*/
    private final int id;
    private final String name;
    private final String category;
    private final String region;
    /** 难度：1 入门 / 2 进阶 / 3 挑战 */
    private final int difficulty;
    private final String summary;
    /** 历史渊源 */
    private final String history;
    /** 工序步骤 ，以 / 分隔 */
    private final String craftSteps;
    /** 传承人故事或口述记述 */
    private final String inheritorStory;

    public Project(int id, String name, String category, String region, int difficulty, String summary) {
        this(id, name, category, region, difficulty, summary, "", "", "");
    }

    /** 带正文的完整构造 **/
    public Project(int id, String name, String category, String region, int difficulty, String summary,
                   String history, String craftSteps, String inheritorStory) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.region = region;
        this.difficulty = difficulty;
        this.summary = summary;
        this.history = history;
        this.craftSteps = craftSteps;
        this.inheritorStory = inheritorStory;
    }

    public int getId(){ return id; }
    public String getName() {
        return name;
    }

    /* 难度下标*/
    public int getDifficultyIndex(){
        int index = difficulty - 1;
        return(index < 0 || index > 2) ? 0 : index;
    }
    public String getCategory() {
        return category;
    }

    public String getRegion() {
        return region;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public String getSummary() {
        return summary;
    }

    public String getHistory() {
        return history;
    }

    public String getCraftSteps() {
        return craftSteps;
    }

    /** 工序按 / 拆成数组；空内容返回空数组，交给界面层决定是否隐藏 */
    public String[] getCraftStepArray() {
        if (craftSteps == null || craftSteps.trim().isEmpty()) {
            return new String[0];
        }
        return craftSteps.split("/");
    }

    public String getInheritorStory() {
        return inheritorStory;
    }

    /** 封面占位文字：取项目名首字，后续替换为 assets 内的图片 */
    public String getCoverText() {
        return name.isEmpty() ? "非" : name.substring(0, 1);
    }
}
