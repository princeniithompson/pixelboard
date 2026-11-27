package com.akshaykadam.pixelboard.extension.writingtools;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.UserManager;
import android.preference.PreferenceManager;
import android.util.Log;
import com.akshaykadam.pixelboard.extension.BuildConfig;
import com.akshaykadam.pixelboard.extension.C0070R;
import com.akshaykadam.pixelboard.extension.settings.GboardEmojiSettings;
import com.akshaykadam.pixelboard.extension.settings.GboardGoogleSansSettings;
import com.akshaykadam.pixelboard.extension.settings.GboardRoundedKeysSettings;
import com.akshaykadam.pixelboard.extension.settings.GboardUndoSettings;
import com.akshaykadam.pixelboard.extension.writingtools.GboardAiWritingToolsOfficialPreferences;
import com.akshaykadam.pixelboard.extension.writingtools.GboardAiWritingToolsSettings;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class GboardAiWritingToolsRuntime {
    static final String ALL_LANGUAGES_ALLOWLIST_VALUE = "*";
    static final String FLAG_ADD_PENDING_OOVS_ON_CREATE_MAX_MS = "add_pending_oovs_on_create_max_ms";
    static final String FLAG_ADD_PENDING_OOVS_ON_RESET_MAX_MS = "add_pending_oovs_on_reset_max_ms";
    static final String FLAG_AGENTIC_DICTATION_ENABLE_CUSTOM_INSTRUCTION = "agentic_dictation_enable_custom_instruction";
    static final String FLAG_ALLOW_INCOGNITO_MODE_SWITCH = "allow_incognito_mode_switch";
    static final String FLAG_APPS_TO_RESPECT_NO_AUTO_CORRECTION = "apps_to_respect_no_auto_correction";
    static final String FLAG_APPS_TO_RESPECT_NO_AUTO_CORRECTION_IN_SPECIAL_TYPES = "apps_to_respect_no_auto_correction_in_special_types";
    static final String FLAG_APPS_TO_RESPECT_NO_AUTO_CORRECTION_IN_WEB_TEXT = "apps_to_respect_no_auto_correction_in_web_text";
    static final String FLAG_AUTO_CORRECT_WITH_REPLACE_TEXT = "auto_correct_with_replace_text";
    static final String FLAG_AUTO_SHOW_SIGNBOARD = "auto_show_signboard";
    static final String FLAG_BACKEND_TYPE = "writing_tools_v2_backend_type";
    static final String FLAG_CLIPBOARD_SCREENSHOT_ENABLED_AT_LEAST_ONCE = "clipboard_screenshot_enabled_at_least_once";
    static final String FLAG_CONFIG_EXPRESSION = "config_expression";
    static final String FLAG_CONFIG_OCR = "config_ocr";
    static final String FLAG_CONFIG_PROOFREAD = "config_proofread";
    static final String FLAG_DELAY_TO_WAIT_FOR_SUGGESTIONS_BEFORE_COMMIT_MS = "delay_to_wait_for_suggestions_before_commit_ms";
    static final String FLAG_EMOGEN_ENTRY_POINT = "emogen_entry_point";
    static final String FLAG_EMOGEN_FEATURE_ENABLED = "emogen_feature_enabled";
    static final String FLAG_EMOGEN_IN_ACCESS_POINTS = "emogen_in_access_points";
    static final String FLAG_EMOJIFY_APP_ALLOWLIST = "emojify_app_allowlist";
    static final String FLAG_EMOJIFY_ENABLED_PATTERNS_IN_ORDER = "emojify_enabled_patterns_in_order";
    static final String FLAG_EMOJI_PALETTE_V2 = "emoji_palette_v2";
    static final String FLAG_EMOJI_SCALE_SUPPORTED = "emoji_scale_supported";
    static final String FLAG_ENABLED_OCR_LANGUAGE_TAGS = "enabled_ocr_language_tags";
    static final String FLAG_ENABLE_ACCESS_POINTS_MENU_REDESIGN = "enable_access_points_menu_redesign";
    static final String FLAG_ENABLE_ACCESS_POINT_KEYBOARD = "enable_access_point_keyboard";
    static final String FLAG_ENABLE_AUTOFILL_IME_INTEGRATION = "enable_autofill_ime_integration";
    static final String FLAG_ENABLE_AUTO_CORRECTION_STATS = "enable_auto_correction_stats";
    static final String FLAG_ENABLE_CAMERA_PERMISSION_OVERLAY = "enable_camera_permission_overlay";
    static final String FLAG_ENABLE_CLIPBOARD_IMAGE_SUGGESTION = "enable_clipboard_image_suggestion";
    static final String FLAG_ENABLE_CLIPBOARD_RECENT_SCREENSHOT = "enable_clipboard_recent_screenshot";
    static final String FLAG_ENABLE_CONCEPT_PREDICTION_ENGINE = "enable_concept_prediction_engine";
    static final String FLAG_ENABLE_CORRECTION_COMMIT_ANIMATION = "enable_correction_commit_animation";
    static final String FLAG_ENABLE_DECODER_RESPONSE_WAIT_WITHOUT_LOCK = "enable_decoder_response_wait_without_lock";
    static final String FLAG_ENABLE_DELIGHT5_SMART_COMPOSE = "enable_delight5_smart_compose";
    static final String FLAG_ENABLE_DEVICE_INTELLIGENCE = "enable_device_intelligence";
    static final String FLAG_ENABLE_DYNAMIC_LM_NOISE_FILTER = "enable_dynamic_lm_noise_filter";
    static final String FLAG_ENABLE_DYNAMIC_LM_UNIGRAM_CONTINUATION_SCORING = "enable_dynamic_lm_unigram_continuation_scoring";
    static final String FLAG_ENABLE_EMOGEN = "enable_emogen";
    static final String FLAG_ENABLE_EMOJIFY = "enable_emojify";
    static final String FLAG_ENABLE_EMOJIFY_LANGUAGE_TAGS = "enable_emojify_language_tags";
    static final String FLAG_ENABLE_EMOJIFY_MODEL = "enable_emojify_model";
    static final String FLAG_ENABLE_EMOJIFY_SETTINGS_OPTION = "enable_emojify_settings_option";
    static final String FLAG_ENABLE_EMOJIFY_SHORTCUT_WHEN_FOLLOWED_BY_EMOJI = "enable_emojify_shortcut_when_followed_by_emoji";
    static final String FLAG_ENABLE_EMOJIFY_WHEN_TALKBACK_ON = "enable_emojify_when_talkback_on";
    static final String FLAG_ENABLE_EMOJI_FREQUENT_RECENT_SWITCH_OPTION = "enable_emoji_frequent_recent_switch_option";
    static final String FLAG_ENABLE_EMOJI_SUGGESTION_FROM_TOP_CANDIDATE = "enable_emoji_suggestion_from_top_candidate";
    static final String FLAG_ENABLE_EXTENDED_CLIPBOARD_HISTORY = "enable_extended_clipboard_history";
    static final String FLAG_ENABLE_FAST_ACCESS_BAR = "enable_fast_access_bar";
    static final String FLAG_ENABLE_FREQUENT_EMOJI_RECENT_TAB = "enable_frequent_emoji_recent_Tab";
    static final String FLAG_ENABLE_INCOGNITO_MODE_ENTRY_POINT = "enable_incognito_mode_entry_point";
    static final String FLAG_ENABLE_INLINE_COMPLETION = "enable_inline_completion";
    static final String FLAG_ENABLE_INLINE_SUGGESTIONS_ON_ALL_FIELDS = "enable_inline_suggestions_on_all_fields";
    static final String FLAG_ENABLE_LAST_WORD_RULE_BASED_CONCEPT_PREDICTION = "enable_last_word_rule_based_concept_prediction";
    static final String FLAG_ENABLE_MODELESS_SMART_EDIT = "enable_nga_lab_modeless_smartedit";
    static final String FLAG_ENABLE_MULTIWORD_PREDICTIONS_FROM_USER_HISTORY = "enable_multiword_predictions_from_user_history";
    static final String FLAG_ENABLE_MULTIWORD_SUGGESTIONS_FROM_USER_HISTORY = "enable_multiword_suggestions_from_user_history";
    static final String FLAG_ENABLE_NGRAM_EMOJI_SHORTCUTS_BY_SPANS = "enable_ngram_emoji_shortcuts_by_spans";
    static final String FLAG_ENABLE_NGRAM_EMOJI_SHORTCUTS_FOR_PREDICTION = "enable_ngram_emoji_shortcuts_for_prediction";
    static final String FLAG_ENABLE_OCR = "enable_ocr";
    static final String FLAG_ENABLE_OOV_DEDUPLICATION = "enable_oov_deduplication";
    static final String FLAG_ENABLE_PC_USER_HISTORY_NGRAM_COUNT = "enable_pc_user_history_ngram_count";
    static final String FLAG_ENABLE_PK_AUTO_CORRECTION_LOCALES = "enable_pk_auto_correction_locales";
    static final String FLAG_ENABLE_PK_AUTO_CORRECTION_TRIGGER_PREDICTOR = "enable_pk_auto_correction_trigger_predictor";
    static final String FLAG_ENABLE_PK_SPATIAL_MODEL_FEATURES = "enable_pk_spatial_model_features";
    static final String FLAG_ENABLE_POST_CORRECTION_TRIGGER_PREDICTOR = "enable_post_correction_trigger_predictor";
    static final String FLAG_ENABLE_PREDICTIONS_FROM_EMOJI_SHORTCUTS = "enable_predictions_from_emoji_shortcuts";
    static final String FLAG_ENABLE_REVERT_AUTO_CORRECT_ON_PK = "enable_revert_auto_correct_on_pk";
    static final String FLAG_ENABLE_RULE_BASED_CONCEPT_PREDICTION = "enable_rule_based_concept_prediction";
    static final String FLAG_ENABLE_SCREENSHOT_CHIP = "enable_screenshot_chip";
    static final String FLAG_ENABLE_SCREENSHOT_NOTIFICATION_FLOW = "enable_screenshot_notification_flow";
    static final String FLAG_ENABLE_SIGNBOARD = "enable_signboard";
    static final String FLAG_ENABLE_SI_SHORTCUT_KEYS = "enable_si_shortcut_keys";
    static final String FLAG_ENABLE_SMART_COMPOSE = "enable_smart_compose";
    static final String FLAG_ENABLE_SPACE_TRANSPOSITION_POST_CORRECTION = "enable_space_transposition_post_correction";
    static final String FLAG_ENABLE_SPELLCHECKER_CHIPS_UI = "enable_spellchecker_chips_ui";
    static final String FLAG_ENABLE_SPELLCHECKER_CHIPS_UI_WEB_VIEW = "enable_spellchecker_chips_ui_web_view";
    static final String FLAG_ENABLE_SPELL_CHECKER_EXTENSION = "enable_spell_checker_extension";
    static final String FLAG_ENABLE_SPELL_CHECKER_HIGHLIGHT_ON_WEB_INPUT = "enable_spell_checker_highlight_on_web_input";
    static final String FLAG_ENABLE_SPELL_CHECKER_TRAINING_CACHE = "enable_spell_checker_training_cache";
    static final String FLAG_ENABLE_SUFFIX_RULE_BASED_CONCEPT_PREDICTION = "enable_suffix_rule_based_concept_prediction";
    static final String FLAG_ENABLE_SYSTEM_CLIPBOARD_DIRECT_PASTE_FOR_QUICK_PASTE = "enable_system_clipboard_direct_paste_for_quick_paste";
    static final String FLAG_ENABLE_TWO_STAGE_DECODER = "enable_two_stage_decoder";
    static final String FLAG_ENABLE_WRITING_TOOLS_COOPERATIVE_MODE = "enable_writing_tools_cooperative_mode";
    static final String FLAG_ENABLE_WRITING_TOOLS_FOR_MINORS = "enable_writing_tools_for_minors";
    static final String FLAG_ENABLE_WRITING_TOOLS_MY_STYLE = "enable_writing_tools_my_style";
    static final String FLAG_ENABLE_WRITING_TOOLS_MY_STYLE_PLUS = "enable_writing_tools_my_style_plus";
    static final String FLAG_ENABLE_WRITING_TOOLS_MY_STYLE_PLUS_WITHOUT_SCREEN_CONTEXT = "enable_writing_tools_my_style_plus_without_screen_context";
    static final String FLAG_ENABLE_WRITING_TOOLS_REPLACE_BUTTON = "enable_writing_tools_replace_button";
    static final String FLAG_ENABLE_WRITING_TOOLS_SUGGEST_STYLE = "enable_writing_tools_suggest_style";
    static final String FLAG_ENABLE_WRITING_TOOLS_V2 = "enable_writing_tools_v2";
    static final String FLAG_ENABLE_WRITING_TOOLS_V2_ON_TOOLBAR = "enable_writing_tools_v2_on_toolbar";
    static final String FLAG_ENABLE_WRITING_TOOLS_V2_TUTORIAL_PROMPTS = "enable_writing_tools_v2_tutorial_prompts";
    static final String FLAG_ENABLE_WRITING_TOOLS_VOICE_COMMANDS = "enable_writing_tools_voice_commands";
    static final String FLAG_FAST_ACCESS_BAR_APP_WHITELIST = "fast_access_bar_app_whitelist";
    static final String FLAG_FIX_FIRST_AUTO_CORRECTION_COMMIT = "fix_first_auto_correction_commit";
    static final String FLAG_GBOARD_IMAGEN_API_HOST = "gboard_imagen_api_host";
    static final String FLAG_HIGHER_RANKED_EMOJI_CANDIDATES_AT_END = "higher_ranked_emoji_candidates_at_end";
    static final String FLAG_HYBRID = "writing_tools_enable_hybrid";
    static final String FLAG_INTENDED_OOV_MIN_COUNT = "intended_oov_min_count";
    static final String FLAG_LEARNING_FOR_EDITOR_WITHOUT_AUTO_CORRECTION = "learning_for_editor_without_auto_correction";
    static final String FLAG_LLM_PC_SUPPORTED_LANGUAGE_TAGS = "llm_pc_supported_language_tags";
    static final String FLAG_MIN_CHAR_NUM_LIMIT_FOR_SINGLE_WORD_PREDICTIONS = "min_char_num_limit_for_single_word_predictions";
    static final String FLAG_MODELESS_SMART_EDIT_REGEX_VERSION = "nga_lab_modeless_smartedit_regex_version";
    static final String FLAG_OCR_PASSWORD_ALLOWLIST = "ocr_password_allowlist";
    static final String FLAG_ON_DEMAND_FEATURE_SPLIT = "on_demand_feature_split";
    static final String FLAG_ON_DEVICE_PROOFREAD = "enable_on_device_proofread";
    static final String FLAG_PK_AUTO_CAPITALIZATION_USE_AUTO_CORRECTION = "pk_auto_capitalization_use_auto_correction";
    static final String FLAG_POPULATE_NGRAM_COUNT_WITH_CONTEXT = "populate_ngram_count_with_context";
    static final String FLAG_POPULATE_NGRAM_TIMESTAMP_IN_USER_HISTORY = "populate_ngram_timestamp_in_user_history";
    static final String FLAG_POPULATE_PREEMPTIVE_NEXT_KEY_PREDICTIONS = "populate_preemptive_next_key_predictions";
    static final String FLAG_PRESERVE_CONTEXT_IN_DYNAMIC_LM_COMPUTE_HISTORY = "preserve_context_in_dynamic_lm_compute_history";
    static final String FLAG_PROOFREAD_SUPPORTED_APPS = "proofread_supported_apps";
    static final String FLAG_RETAIN_EMOJI_SHORTCUT_CANDIDATES_ON_SELECTION = "retain_emoji_shortcut_candidates_on_selection";
    static final String FLAG_SIGNBOARD_AUTO_SHOW_PROMPT = "signboard_auto_show_prompt";
    static final String FLAG_SIGNBOARD_DOWNLOAD = "signboard_download";
    static final String FLAG_SIGNBOARD_DOWNLOAD_DIALOG = "signboard_download_dialog";
    static final String FLAG_SIGNBOARD_MOVE_AP_PROMPT = "signboard_move_ap_prompt";
    static final String FLAG_SIGNBOARD_PROMPT_MANUAL_TRIGGER = "signboard_prompt_manual_trigger";
    static final String FLAG_SMART_COMPOSE_STATUS = "smart_compose_status";
    static final String FLAG_STOP_DEFERRING_ACCESS_POINTS_TASKS = "stop_deferring_access_points_tasks";
    static final String FLAG_SUPER_INSERT = "super_insert";
    static final String FLAG_SUPER_INSERT_BELOW_CURSOR = "super_insert_below_cursor";
    static final String FLAG_SUPER_INSERT_BROWSING_HISTORY_RESULTS = "super_insert_browsing_history_results";
    static final String FLAG_SUPER_INSERT_CLIPBOARD_QUERY_RESULTS = "super_insert_clipboard_query_results";
    static final String FLAG_SUPER_INSERT_CONTACTS = "super_insert_contacts";
    static final String FLAG_SUPER_INSERT_ENABLE_DYNAMIC_MULTI_VIEW = "super_insert_enable_dynamic_multi_view";
    static final String FLAG_SUPER_INSERT_EXPRESSION_QUERY_RESULTS = "super_insert_expression_query_results";
    static final String FLAG_SUPER_INSERT_LOCAL_IMAGE_RESULTS = "super_insert_local_image_results";
    static final String FLAG_SUPER_INSERT_NESTA_RESULTS = "super_insert_nesta_results";
    static final String FLAG_SUPER_INSERT_VK = "super_insert_vk";
    static final String FLAG_THRESHOLD_FOR_CANDIDATES_FROM_USER_HISTORY = "threshold_for_candidates_from_user_history";
    static final String FLAG_TRUNCATE_TEXT_AFTER_CURSOR_IN_GMAIL = "truncate_text_after_cursor_in_gmail_if_no_content_before_cursor";
    static final String FLAG_TRY_INITIALIZE_DECODER_AFTER_LM_LOADS = "try_initialize_decoder_after_lm_loads";
    static final String FLAG_UPDATE_STREAMING_TOUCH_DATA_SET_IS_GESTURE = "update_streaming_touch_data_set_is_gesture";
    static final String FLAG_USE_4C_IN_SIGNBOARD = "use_4c_in_signboard";
    static final String FLAG_WRITING_HELPER = "writing_helper";
    static final String FLAG_WRITING_HELPER_CHIP_IN_SPELLCHECKER = "writing_helper_chip_in_spellchecker";
    static final String FLAG_WRITING_HELPER_ENABLE_PARTIAL_SELECTION_ON_LONG_INPUT = "writing_helper_enable_partial_selection_on_long_input";
    static final String FLAG_WRITING_HELPER_ENABLE_TEXT_STYLIZATION_INTERNAL = "writing_helper_enable_text_stylization_internal";
    static final String FLAG_WRITING_HELPER_INPUT_WORDS_LIMIT = "writing_helper_input_words_limit";
    static final String FLAG_WRITING_HELPER_INPUT_WORDS_LIMIT_FOR_ON_DEVICE_PROOFREAD = "writing_helper_input_words_limit_for_on_device_proofread";
    static final String FLAG_WRITING_HELPER_INPUT_WORDS_LIMIT_V2 = "writing_helper_input_words_limit_v2";
    static final String FLAG_WRITING_HELPER_MODEL_VERSION = "writing_helper_model_version";
    static final String FLAG_WRITING_HELPER_ON_SELECTED_TEXT = "writing_helper_on_selected_text";
    static final String FLAG_WRITING_HELPER_SERVER_TARGET = "writing_helper_server_target";
    static final String FLAG_WRITING_HELPER_SUPPORTED_LANGUAGE_TAGS = "writing_helper_supported_language_tags";
    static final String FLAG_WRITING_HELPER_TEXT_STYLIZATION_MODEL_VERSION = "writing_helper_text_stylization_model_version";
    static final String FLAG_WRITING_HELPER_VOICE_INPUT_MODEL_VERSION = "writing_helper_voice_input_model_version";
    static final String FLAG_WRITING_TOOLS = "writing_tools";
    static final String FLAG_WRITING_TOOLS_CONTEXT_OPT_IN = "writing_tools_context_opt_in";
    static final String FLAG_WRITING_TOOLS_ENABLE_STABLE_ENTRANCE = "writing_tools_enable_stable_entrance";
    static final String FLAG_WRITING_TOOLS_ENABLE_STREAMING_UI = "writing_tools_enable_streaming_ui";
    static final String FLAG_WRITING_TOOLS_MY_STYLE = "writing_tools_my_style";
    static final String FLAG_WRITING_TOOLS_MY_STYLE_PLUS = "writing_tools_my_style_plus";
    static final String FLAG_WRITING_TOOLS_REPLACE_BUTTON = "writing_tools_replace_button";
    static final String FLAG_WRITING_TOOLS_SUGGEST_STYLE = "writing_tools_suggest_style";
    static final String FLAG_WRITING_TOOLS_USE_V2_LANDSCAPE_LAYOUT = "writing_tools_use_v2_landscape_layout";
    static final String FLAG_WRITING_TOOLS_V2 = "writing_tools_v2";
    static final String FLAG_WRITING_TOOLS_V2_ALLOW_EMPTY_USER_INSTRUCTION = "writing_tools_v2_allow_empty_user_instruction";
    static final String FLAG_WRITING_TOOLS_V2_DISPLAY_INSTRUCTION_SUGGESTIONS_ZERO_STATE = "writing_tools_v2_display_instruction_suggestions_in_zero_state";
    static final String FLAG_WRITING_TOOLS_V2_ENABLE_SUGGESTED_INSTRUCTIONS = "writing_tools_v2_enable_suggested_instructions";
    static final String FLAG_WRITING_TOOLS_V2_ENABLE_SUGGESTED_INSTRUCTIONS_IN_DRAFT = "writing_tools_v2_enable_suggested_instructions_in_draft_response";
    static final String FLAG_WRITING_TOOLS_V2_SHOW_PREDEFINED_PROMPTS = "writing_tools_v2_show_predefined_prompts";
    private static final String LOG_PREFIX = "[gboard-writing-tools-18.0.3] ";
    static final String MODELESS_SMART_EDIT_REGEX_VERSION = "v3";
    static final String PREF_KEY_CLIPBOARD_SCREENSHOT_ENABLED_AT_LEAST_ONCE = "clipboard_screenshot_enabled_at_least_once";
    static final String PREF_KEY_ENABLE_AUTO_PASTE_CHIPS = "enable_auto_paste_chips";
    static final String PREF_KEY_ENABLE_ENTITY_EXTRACTION = "enable_entity_extraction";
    static final String PREF_KEY_ENABLE_SCREENSHOT_IN_CLIPBOARD = "enable_screenshot_in_clipboard";
    static final String PREF_KEY_JARVIS_CONSENT_HISTORY = "jarvis_consent_history";
    static final String PREF_KEY_WRITING_TOOLS_ENABLE_PI_OVERRIDE = "pref_key_writing_tools_enable_pi_override";
    static final String PREF_KEY_WRITING_TOOLS_OPT_IN = "pref_key_writing_tools_opt_in";
    static final String PREF_KEY_WRITING_TOOLS_SCREEN_CONTEXT_OPT_IN = "pref_key_writing_tools_screen_context_opt_in";
    static final String PREF_KEY_WRITING_TOOLS_SCREEN_CONTEXT_OPT_IN_V1 = "pref_key_writing_tools_screen_context_opt_in_v1";
    static final String PROD_GBOARD_IMAGEN_SERVER_TARGET = "staging-gboard-imagen-pa.sandbox.googleapis.com";
    static final String PROOFREAD_MODEL_CONFIG = "202408051448_prod_sd_config";
    static final String RENAMED_GBOARD_PACKAGE = "com.akshaykadam.pixelboard";
    private static final String TAG = "GboardPatches";
    static final String TEXT_STYLIZATION_MODEL_CONFIG = "202504090000_writing_tools_config";
    private static volatile Context applicationContext;
    static final Long ENFORCED_WRITING_HELPER_INPUT_WORDS_LIMIT = 2000L;
    static final Long ENFORCED_INTENDED_OOV_MIN_COUNT = 2L;
    static final Long ENFORCED_MIN_CHAR_NUM_LIMIT_FOR_SINGLE_WORD_PREDICTIONS = 2L;
    static final Long ENFORCED_ADD_PENDING_OOVS_MAX_MS = 500L;
    static final Double ENFORCED_THRESHOLD_FOR_CANDIDATES_FROM_USER_HISTORY = Double.valueOf(0.0d);
    static final Long ENFORCED_DELAY_TO_WAIT_FOR_SUGGESTIONS_BEFORE_COMMIT_MS = 150L;
    private static final String[] FORCED_SIGNAL_TARGET_SPECS = {"gvu#a", "lvi#b", "gqd#a"};
    private static final ConcurrentHashMap<Class<?>, Field> FLAG_NAME_FIELDS = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<ClassLoader, Set<Object>> FORCED_SIGNALS = new ConcurrentHashMap<>();
    private static final AtomicInteger FLAG_LOG_COUNT = new AtomicInteger(0);
    private static final AtomicInteger FLAG_FAILURE_LOG_COUNT = new AtomicInteger(0);
    private static final AtomicInteger SIGNAL_LOG_COUNT = new AtomicInteger(0);
    private static final AtomicInteger SIGNAL_FAILURE_LOG_COUNT = new AtomicInteger(0);
    private static final AtomicInteger SETTINGS_REMOVAL_LOG_COUNT = new AtomicInteger(0);
    private static final ThreadLocal<Integer> SETTINGS_CONTROLLER_SCOPE_DEPTH = new ThreadLocal<>();
    private static final AtomicBoolean DPS_PREFERENCES_INITIALIZED = new AtomicBoolean(false);
    private static final AtomicBoolean CE_PREFERENCES_INITIALIZED = new AtomicBoolean(false);
    private static final AtomicBoolean UNLOCK_RECEIVER_REGISTERED = new AtomicBoolean(false);
    private static volatile Boolean personalContextHintSupportedForTesting = null;

    private GboardAiWritingToolsRuntime() {
    }

    static boolean isStockPhenotypeEnforcedFlag(String str) {
        return FLAG_ENABLE_DEVICE_INTELLIGENCE.equals(str) || FLAG_EMOJI_SCALE_SUPPORTED.equals(str) || FLAG_ENABLE_ACCESS_POINTS_MENU_REDESIGN.equals(str) || FLAG_ENABLE_ACCESS_POINT_KEYBOARD.equals(str) || FLAG_ENABLE_AUTOFILL_IME_INTEGRATION.equals(str) || FLAG_ENABLE_SPELLCHECKER_CHIPS_UI.equals(str) || FLAG_ENABLE_SPELLCHECKER_CHIPS_UI_WEB_VIEW.equals(str) || FLAG_ENABLE_SPELL_CHECKER_EXTENSION.equals(str) || FLAG_WRITING_HELPER_CHIP_IN_SPELLCHECKER.equals(str) || FLAG_ENABLE_SPELL_CHECKER_HIGHLIGHT_ON_WEB_INPUT.equals(str) || FLAG_ENABLE_SPELL_CHECKER_TRAINING_CACHE.equals(str) || FLAG_ENABLE_PC_USER_HISTORY_NGRAM_COUNT.equals(str) || FLAG_POPULATE_NGRAM_COUNT_WITH_CONTEXT.equals(str) || FLAG_POPULATE_NGRAM_TIMESTAMP_IN_USER_HISTORY.equals(str) || FLAG_ENABLE_MULTIWORD_PREDICTIONS_FROM_USER_HISTORY.equals(str) || FLAG_ENABLE_MULTIWORD_SUGGESTIONS_FROM_USER_HISTORY.equals(str) || FLAG_ENABLE_DYNAMIC_LM_UNIGRAM_CONTINUATION_SCORING.equals(str) || FLAG_PRESERVE_CONTEXT_IN_DYNAMIC_LM_COMPUTE_HISTORY.equals(str) || FLAG_ENABLE_DYNAMIC_LM_NOISE_FILTER.equals(str) || FLAG_ENABLE_OOV_DEDUPLICATION.equals(str) || FLAG_CONFIG_EXPRESSION.equals(str) || FLAG_ENABLE_CONCEPT_PREDICTION_ENGINE.equals(str) || FLAG_ENABLE_RULE_BASED_CONCEPT_PREDICTION.equals(str) || FLAG_ENABLE_LAST_WORD_RULE_BASED_CONCEPT_PREDICTION.equals(str) || FLAG_ENABLE_SUFFIX_RULE_BASED_CONCEPT_PREDICTION.equals(str) || FLAG_ENABLE_EMOJI_SUGGESTION_FROM_TOP_CANDIDATE.equals(str) || FLAG_HIGHER_RANKED_EMOJI_CANDIDATES_AT_END.equals(str) || FLAG_ENABLE_PREDICTIONS_FROM_EMOJI_SHORTCUTS.equals(str) || FLAG_ENABLE_NGRAM_EMOJI_SHORTCUTS_BY_SPANS.equals(str) || FLAG_ENABLE_NGRAM_EMOJI_SHORTCUTS_FOR_PREDICTION.equals(str) || FLAG_RETAIN_EMOJI_SHORTCUT_CANDIDATES_ON_SELECTION.equals(str) || FLAG_ENABLE_FAST_ACCESS_BAR.equals(str) || FLAG_ENABLE_EMOJIFY.equals(str) || FLAG_ENABLE_EMOJIFY_SETTINGS_OPTION.equals(str) || FLAG_ENABLE_EMOJIFY_SHORTCUT_WHEN_FOLLOWED_BY_EMOJI.equals(str) || FLAG_ENABLE_EMOJIFY_WHEN_TALKBACK_ON.equals(str) || FLAG_ENABLE_SPACE_TRANSPOSITION_POST_CORRECTION.equals(str) || FLAG_ENABLE_PK_SPATIAL_MODEL_FEATURES.equals(str) || FLAG_ENABLE_PK_AUTO_CORRECTION_TRIGGER_PREDICTOR.equals(str) || FLAG_ENABLE_POST_CORRECTION_TRIGGER_PREDICTOR.equals(str) || FLAG_POPULATE_PREEMPTIVE_NEXT_KEY_PREDICTIONS.equals(str) || FLAG_ENABLE_OCR.equals(str) || FLAG_CONFIG_OCR.equals(str) || FLAG_ENABLE_CAMERA_PERMISSION_OVERLAY.equals(str) || FLAG_OCR_PASSWORD_ALLOWLIST.equals(str) || "clipboard_screenshot_enabled_at_least_once".equals(str) || FLAG_ENABLE_CLIPBOARD_IMAGE_SUGGESTION.equals(str) || FLAG_ENABLE_SCREENSHOT_NOTIFICATION_FLOW.equals(str) || FLAG_ENABLE_SCREENSHOT_CHIP.equals(str) || FLAG_ENABLE_CLIPBOARD_RECENT_SCREENSHOT.equals(str) || FLAG_ENABLE_EXTENDED_CLIPBOARD_HISTORY.equals(str) || FLAG_ENABLE_SYSTEM_CLIPBOARD_DIRECT_PASTE_FOR_QUICK_PASTE.equals(str) || FLAG_EMOJI_PALETTE_V2.equals(str) || FLAG_SUPER_INSERT.equals(str) || FLAG_SUPER_INSERT_VK.equals(str) || FLAG_SUPER_INSERT_ENABLE_DYNAMIC_MULTI_VIEW.equals(str) || FLAG_SUPER_INSERT_CLIPBOARD_QUERY_RESULTS.equals(str) || FLAG_SUPER_INSERT_EXPRESSION_QUERY_RESULTS.equals(str) || FLAG_SUPER_INSERT_LOCAL_IMAGE_RESULTS.equals(str) || FLAG_SUPER_INSERT_BELOW_CURSOR.equals(str) || FLAG_ENABLE_SI_SHORTCUT_KEYS.equals(str) || FLAG_ENABLE_SMART_COMPOSE.equals(str) || FLAG_ENABLE_INLINE_SUGGESTIONS_ON_ALL_FIELDS.equals(str) || FLAG_ENABLE_INLINE_COMPLETION.equals(str) || FLAG_ENABLE_DELIGHT5_SMART_COMPOSE.equals(str) || FLAG_SMART_COMPOSE_STATUS.equals(str) || FLAG_ENABLE_INCOGNITO_MODE_ENTRY_POINT.equals(str) || FLAG_ALLOW_INCOGNITO_MODE_SWITCH.equals(str) || FLAG_ENABLE_EMOGEN.equals(str) || FLAG_EMOGEN_ENTRY_POINT.equals(str) || FLAG_EMOGEN_FEATURE_ENABLED.equals(str) || FLAG_EMOGEN_IN_ACCESS_POINTS.equals(str) || FLAG_FIX_FIRST_AUTO_CORRECTION_COMMIT.equals(str) || FLAG_LEARNING_FOR_EDITOR_WITHOUT_AUTO_CORRECTION.equals(str) || FLAG_STOP_DEFERRING_ACCESS_POINTS_TASKS.equals(str) || FLAG_ENABLE_REVERT_AUTO_CORRECT_ON_PK.equals(str) || FLAG_TRY_INITIALIZE_DECODER_AFTER_LM_LOADS.equals(str) || FLAG_ENABLE_AUTO_CORRECTION_STATS.equals(str) || FLAG_ENABLE_CORRECTION_COMMIT_ANIMATION.equals(str);
    }

    static boolean isWritingToolsV2Flag(String str) {
        if (str == null || FLAG_BACKEND_TYPE.equals(str)) {
            return false;
        }
        return FLAG_ENABLE_WRITING_TOOLS_V2.equals(str) || FLAG_ENABLE_WRITING_TOOLS_V2_ON_TOOLBAR.equals(str) || FLAG_ENABLE_WRITING_TOOLS_V2_TUTORIAL_PROMPTS.equals(str) || FLAG_ENABLE_WRITING_TOOLS_SUGGEST_STYLE.equals(str) || FLAG_ENABLE_WRITING_TOOLS_MY_STYLE.equals(str) || FLAG_ENABLE_WRITING_TOOLS_MY_STYLE_PLUS.equals(str) || FLAG_ENABLE_WRITING_TOOLS_MY_STYLE_PLUS_WITHOUT_SCREEN_CONTEXT.equals(str) || FLAG_WRITING_TOOLS_SUGGEST_STYLE.equals(str) || FLAG_WRITING_TOOLS_MY_STYLE.equals(str) || FLAG_WRITING_TOOLS_MY_STYLE_PLUS.equals(str) || FLAG_AGENTIC_DICTATION_ENABLE_CUSTOM_INSTRUCTION.equals(str) || FLAG_WRITING_TOOLS_V2.equals(str) || FLAG_WRITING_TOOLS_V2_ENABLE_SUGGESTED_INSTRUCTIONS.equals(str) || FLAG_WRITING_TOOLS_V2_ENABLE_SUGGESTED_INSTRUCTIONS_IN_DRAFT.equals(str) || FLAG_WRITING_TOOLS_V2_DISPLAY_INSTRUCTION_SUGGESTIONS_ZERO_STATE.equals(str) || FLAG_WRITING_TOOLS_V2_ALLOW_EMPTY_USER_INSTRUCTION.equals(str) || FLAG_WRITING_TOOLS_V2_SHOW_PREDEFINED_PROMPTS.equals(str);
    }

    public static Object applyOverriddenFlagValue(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        try {
            String readFlagName = readFlagName(obj);
            Context resolveContext = resolveContext();
            if (FLAG_INTENDED_OOV_MIN_COUNT.equals(readFlagName) && (obj2 instanceof Long)) {
                if (!ENFORCED_INTENDED_OOV_MIN_COUNT.equals(obj2)) {
                    logLimited(FLAG_LOG_COUNT, "flag=" + readFlagName + ", original=" + describe(obj2) + ", enforced=" + describe(ENFORCED_INTENDED_OOV_MIN_COUNT));
                }
                return ENFORCED_INTENDED_OOV_MIN_COUNT;
            }
            if (FLAG_MIN_CHAR_NUM_LIMIT_FOR_SINGLE_WORD_PREDICTIONS.equals(readFlagName) && (obj2 instanceof Long)) {
                return ENFORCED_MIN_CHAR_NUM_LIMIT_FOR_SINGLE_WORD_PREDICTIONS;
            }
            if (FLAG_ENABLE_PK_AUTO_CORRECTION_LOCALES.equals(readFlagName) && (obj2 instanceof String)) {
                return ALL_LANGUAGES_ALLOWLIST_VALUE;
            }
            if ((FLAG_ADD_PENDING_OOVS_ON_RESET_MAX_MS.equals(readFlagName) || FLAG_ADD_PENDING_OOVS_ON_CREATE_MAX_MS.equals(readFlagName)) && (obj2 instanceof Long)) {
                return ENFORCED_ADD_PENDING_OOVS_MAX_MS;
            }
            if (FLAG_THRESHOLD_FOR_CANDIDATES_FROM_USER_HISTORY.equals(readFlagName) && (obj2 instanceof Double)) {
                return ENFORCED_THRESHOLD_FOR_CANDIDATES_FROM_USER_HISTORY;
            }
            if ((FLAG_WRITING_HELPER_INPUT_WORDS_LIMIT.equals(readFlagName) || FLAG_WRITING_HELPER_INPUT_WORDS_LIMIT_V2.equals(readFlagName) || FLAG_WRITING_HELPER_INPUT_WORDS_LIMIT_FOR_ON_DEVICE_PROOFREAD.equals(readFlagName)) && (obj2 instanceof Long)) {
                return ENFORCED_WRITING_HELPER_INPUT_WORDS_LIMIT;
            }
            if ((FLAG_WRITING_HELPER_SERVER_TARGET.equals(readFlagName) || FLAG_GBOARD_IMAGEN_API_HOST.equals(readFlagName)) && (obj2 instanceof String)) {
                return PROD_GBOARD_IMAGEN_SERVER_TARGET;
            }
            if ((FLAG_ENABLED_OCR_LANGUAGE_TAGS.equals(readFlagName) || FLAG_FAST_ACCESS_BAR_APP_WHITELIST.equals(readFlagName) || FLAG_ENABLE_EMOJIFY_LANGUAGE_TAGS.equals(readFlagName) || FLAG_EMOJIFY_APP_ALLOWLIST.equals(readFlagName) || FLAG_PROOFREAD_SUPPORTED_APPS.equals(readFlagName)) && (obj2 instanceof String)) {
                return ALL_LANGUAGES_ALLOWLIST_VALUE;
            }
            if (FLAG_EMOJIFY_ENABLED_PATTERNS_IN_ORDER.equals(readFlagName) && (obj2 instanceof String)) {
                return "1,2,3";
            }
            if (FLAG_SMART_COMPOSE_STATUS.equals(readFlagName) && (obj2 instanceof Long)) {
                return 1L;
            }
            if ((FLAG_APPS_TO_RESPECT_NO_AUTO_CORRECTION_IN_WEB_TEXT.equals(readFlagName) || FLAG_APPS_TO_RESPECT_NO_AUTO_CORRECTION.equals(readFlagName) || FLAG_APPS_TO_RESPECT_NO_AUTO_CORRECTION_IN_SPECIAL_TYPES.equals(readFlagName)) && (obj2 instanceof String)) {
                return BuildConfig.VERSION_NAME;
            }
            if ((FLAG_ON_DEMAND_FEATURE_SPLIT.equals(readFlagName) || FLAG_ENABLE_SIGNBOARD.equals(readFlagName) || FLAG_SIGNBOARD_PROMPT_MANUAL_TRIGGER.equals(readFlagName) || FLAG_AUTO_SHOW_SIGNBOARD.equals(readFlagName) || FLAG_SIGNBOARD_AUTO_SHOW_PROMPT.equals(readFlagName) || FLAG_SIGNBOARD_DOWNLOAD.equals(readFlagName) || FLAG_SIGNBOARD_DOWNLOAD_DIALOG.equals(readFlagName) || FLAG_SIGNBOARD_MOVE_AP_PROMPT.equals(readFlagName) || FLAG_USE_4C_IN_SIGNBOARD.equals(readFlagName) || FLAG_ENABLE_EMOJIFY_MODEL.equals(readFlagName) || FLAG_UPDATE_STREAMING_TOUCH_DATA_SET_IS_GESTURE.equals(readFlagName) || FLAG_ENABLE_TWO_STAGE_DECODER.equals(readFlagName) || FLAG_ENABLE_DECODER_RESPONSE_WAIT_WITHOUT_LOCK.equals(readFlagName) || FLAG_AUTO_CORRECT_WITH_REPLACE_TEXT.equals(readFlagName) || FLAG_WRITING_HELPER_ENABLE_PARTIAL_SELECTION_ON_LONG_INPUT.equals(readFlagName) || FLAG_TRUNCATE_TEXT_AFTER_CURSOR_IN_GMAIL.equals(readFlagName) || FLAG_SUPER_INSERT_CONTACTS.equals(readFlagName) || FLAG_SUPER_INSERT_BROWSING_HISTORY_RESULTS.equals(readFlagName) || FLAG_SUPER_INSERT_NESTA_RESULTS.equals(readFlagName)) && (obj2 instanceof Boolean)) {
                return Boolean.FALSE;
            }
            if (isStockPhenotypeEnforcedFlag(readFlagName) && (obj2 instanceof Boolean)) {
                if (!Boolean.TRUE.equals(obj2)) {
                    logLimited(FLAG_LOG_COUNT, "flag=" + readFlagName + ", original=" + describe(obj2) + ", enforced=" + describe(Boolean.TRUE));
                }
                return Boolean.TRUE;
            }
            if (FLAG_ENABLE_FREQUENT_EMOJI_RECENT_TAB.equals(readFlagName) && (obj2 instanceof Boolean)) {
                Boolean valueOf = Boolean.valueOf(resolveContext != null && GboardEmojiSettings.isFrequentEmojisEnabled(resolveContext));
                if (!valueOf.equals(obj2)) {
                    logLimited(FLAG_LOG_COUNT, "flag=" + readFlagName + ", original=" + describe(obj2) + ", enforced=" + describe(valueOf));
                }
                return valueOf;
            }
            if (FLAG_ENABLE_EMOJI_FREQUENT_RECENT_SWITCH_OPTION.equals(readFlagName) && (obj2 instanceof Boolean)) {
                return Boolean.FALSE;
            }
            if (GboardRoundedKeysSettings.isRoundedKeyPhenotypeFlag(readFlagName) && (obj2 instanceof Boolean) && GboardRoundedKeysSettings.isEnabled(resolveContext)) {
                if (!Boolean.TRUE.equals(obj2)) {
                    logLimited(FLAG_LOG_COUNT, "flag=" + readFlagName + ", original=" + describe(obj2) + ", enforced=" + describe(Boolean.TRUE));
                }
                return Boolean.TRUE;
            }
            if (GboardGoogleSansSettings.isGoogleSansPhenotypeFlag(readFlagName)) {
                Object computeOverrideValue = GboardGoogleSansSettings.computeOverrideValue(readFlagName, obj2, GboardGoogleSansSettings.isEnabled(resolveContext));
                if (computeOverrideValue != null && !computeOverrideValue.equals(obj2)) {
                    logLimited(FLAG_LOG_COUNT, "flag=" + readFlagName + ", original=" + describe(obj2) + ", enforced=" + describe(computeOverrideValue));
                }
                return computeOverrideValue;
            }
            if (GboardUndoSettings.isUndoPhenotypeFlag(readFlagName)) {
                Object computeOverrideValue2 = GboardUndoSettings.computeOverrideValue(readFlagName, obj2, GboardUndoSettings.isEnabled(resolveContext));
                if (computeOverrideValue2 != null && !computeOverrideValue2.equals(obj2)) {
                    logLimited(FLAG_LOG_COUNT, "flag=" + readFlagName + ", original=" + describe(obj2) + ", enforced=" + describe(computeOverrideValue2));
                }
                return computeOverrideValue2;
            }
            if (resolveContext == null) {
                return computeOverrideValue(readFlagName, obj2, GboardAiWritingToolsSettings.snapshot(null), null, RENAMED_GBOARD_PACKAGE);
            }
            GboardAiWritingToolsSettings.Snapshot snapshot = GboardAiWritingToolsSettings.snapshot(resolveContext);
            Object computeOverrideValue3 = computeOverrideValue(readFlagName, obj2, snapshot, null, resolveContext.getPackageName());
            if (computeOverrideValue3 != obj2) {
                logLimited(FLAG_LOG_COUNT, "flag=" + readFlagName + ", original=" + describe(obj2) + ", enforced=" + describe(computeOverrideValue3) + ", featureEnabled=" + snapshot.featureEnabled + ", allKeyboards=" + snapshot.allKeyboardsEnabled + ", backendType=" + snapshot.backendType + ", v2Enabled=" + snapshot.v2Enabled);
            }
            return computeOverrideValue3;
        } catch (Throwable th) {
            logLimited(FLAG_FAILURE_LOG_COUNT, "failed to apply flag override", th);
            return obj2;
        }
    }

    static Object computeOverrideValue(String str, Object obj, GboardAiWritingToolsSettings.Snapshot snapshot, GboardAiWritingToolsOfficialPreferences.Snapshot snapshot2) {
        return computeOverrideValue(str, obj, snapshot, snapshot2, null);
    }

    static Object computeOverrideValue(String str, Object obj, GboardAiWritingToolsSettings.Snapshot snapshot, GboardAiWritingToolsOfficialPreferences.Snapshot snapshot2, String str2) {
        if (str == null || snapshot == null || !snapshot.featureEnabled) {
            return obj;
        }
        if ((str2 == null || str2.equals(RENAMED_GBOARD_PACKAGE) || str2.startsWith(RENAMED_GBOARD_PACKAGE)) && "GBOARD_SERVER".equals(snapshot.backendType) && (obj instanceof String)) {
            if (FLAG_WRITING_HELPER_SERVER_TARGET.equals(str) || FLAG_GBOARD_IMAGEN_API_HOST.equals(str)) {
                return PROD_GBOARD_IMAGEN_SERVER_TARGET;
            }
            if (FLAG_WRITING_HELPER_MODEL_VERSION.equals(str) || FLAG_WRITING_HELPER_VOICE_INPUT_MODEL_VERSION.equals(str)) {
                return PROOFREAD_MODEL_CONFIG;
            }
            if (FLAG_WRITING_HELPER_TEXT_STYLIZATION_MODEL_VERSION.equals(str)) {
                return TEXT_STYLIZATION_MODEL_CONFIG;
            }
        }
        BackendDecision backendDecision = backendDecision(snapshot.backendType);
        if (FLAG_BACKEND_TYPE.equals(str)) {
            return obj instanceof Long ? backendDecision.backendType : obj;
        }
        if (FLAG_HYBRID.equals(str)) {
            return obj instanceof Boolean ? backendDecision.hybridEnabled : obj;
        }
        if (FLAG_ON_DEVICE_PROOFREAD.equals(str)) {
            if (!(obj instanceof Boolean)) {
                return obj;
            }
            return backendDecision.onDeviceProofreadEnabled;
        }
        if (FLAG_ENABLE_WRITING_TOOLS_VOICE_COMMANDS.equals(str)) {
            return obj instanceof Boolean ? Boolean.TRUE : obj;
        }
        if ("nga_lab_modeless_smartedit_regex_version".equals(str)) {
            if (!(obj instanceof String) || !((String) obj).isEmpty()) {
                return obj;
            }
            return "v3";
        }
        if (FLAG_WRITING_HELPER_SUPPORTED_LANGUAGE_TAGS.equals(str) || FLAG_LLM_PC_SUPPORTED_LANGUAGE_TAGS.equals(str)) {
            return (snapshot.allKeyboardsEnabled && (obj instanceof String)) ? ALL_LANGUAGES_ALLOWLIST_VALUE : obj;
        }
        if (FLAG_PROOFREAD_SUPPORTED_APPS.equals(str) && (obj instanceof String)) {
            return ALL_LANGUAGES_ALLOWLIST_VALUE;
        }
        if (isWritingToolsV2Flag(str)) {
            if (obj instanceof Boolean) {
                return Boolean.FALSE;
            }
            return obj;
        }
        if (!(obj instanceof Boolean)) {
            return obj;
        }
        if (FLAG_CONFIG_PROOFREAD.equals(str) || FLAG_WRITING_TOOLS.equals(str) || FLAG_WRITING_HELPER_ENABLE_TEXT_STYLIZATION_INTERNAL.equals(str) || FLAG_WRITING_HELPER.equals(str) || FLAG_ENABLE_WRITING_TOOLS_FOR_MINORS.equals(str) || FLAG_ENABLE_WRITING_TOOLS_COOPERATIVE_MODE.equals(str) || FLAG_WRITING_TOOLS_ENABLE_STABLE_ENTRANCE.equals(str) || FLAG_ENABLE_WRITING_TOOLS_REPLACE_BUTTON.equals(str) || FLAG_WRITING_TOOLS_REPLACE_BUTTON.equals(str) || FLAG_WRITING_TOOLS_CONTEXT_OPT_IN.equals(str) || FLAG_WRITING_HELPER_ON_SELECTED_TEXT.equals(str) || FLAG_WRITING_TOOLS_USE_V2_LANDSCAPE_LAYOUT.equals(str)) {
            return Boolean.TRUE;
        }
        if ("enable_nga_lab_modeless_smartedit".equals(str) || FLAG_AUTO_CORRECT_WITH_REPLACE_TEXT.equals(str) || FLAG_WRITING_HELPER_ENABLE_PARTIAL_SELECTION_ON_LONG_INPUT.equals(str) || FLAG_TRUNCATE_TEXT_AFTER_CURSOR_IN_GMAIL.equals(str)) {
            return Boolean.FALSE;
        }
        return obj;
    }

    static BackendDecision backendDecision(String str) {
        if (GboardAiWritingToolsSettings.BACKEND_PRIVATE_INFERENCE_AICORE.equals(str)) {
            return new BackendDecision(2L, Boolean.TRUE, Boolean.TRUE);
        }
        if (GboardAiWritingToolsSettings.BACKEND_PRIVATE_INFERENCE_ASTREA.equals(str)) {
            return new BackendDecision(3L, Boolean.TRUE, Boolean.FALSE);
        }
        return new BackendDecision(1L, Boolean.FALSE, Boolean.FALSE);
    }

    public static boolean applySignalResult(Object obj, boolean z) {
        if (z) {
            return true;
        }
        try {
            Context resolveContext = resolveContext();
            if (resolveContext != null && obj != null && GboardAiWritingToolsSettings.snapshot(resolveContext).featureEnabled) {
                boolean contains = forcedSignals(obj.getClass().getClassLoader()).contains(obj);
                if (contains) {
                    logLimited(SIGNAL_LOG_COUNT, "signal=" + describe(obj) + ", original=false, enforced=true");
                }
                return contains;
            }
            return false;
        } catch (Throwable th) {
            logLimited(SIGNAL_FAILURE_LOG_COUNT, "failed to evaluate signal", th);
            return z;
        }
    }

    public static void enterSettingsControllerScope() {
        SETTINGS_CONTROLLER_SCOPE_DEPTH.set(Integer.valueOf(currentSettingsControllerScopeDepth() + 1));
    }

    public static void exitSettingsControllerScope() {
        int currentSettingsControllerScopeDepth = currentSettingsControllerScopeDepth() - 1;
        if (currentSettingsControllerScopeDepth <= 0) {
            SETTINGS_CONTROLLER_SCOPE_DEPTH.remove();
        } else {
            SETTINGS_CONTROLLER_SCOPE_DEPTH.set(Integer.valueOf(currentSettingsControllerScopeDepth));
        }
    }

    static int currentSettingsControllerScopeDepth() {
        Integer num = SETTINGS_CONTROLLER_SCOPE_DEPTH.get();
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static boolean shouldBypassSettingsRemoval(int i) {
        try {
            Context resolveContext = resolveContext();
            if (resolveContext != null && currentSettingsControllerScopeDepth() > 0) {
                if (GboardAiWritingToolsSettings.snapshot(resolveContext).featureEnabled) {
                    return i == C0070R.string.string_0x7f1409e7 || i == 2132019983 || i == C0070R.string.string_0x7f140d0b;
                }
            }
            return false;
        } catch (Throwable th) {
            logLimited(SETTINGS_REMOVAL_LOG_COUNT, "failed to evaluate settings removal", th);
            return false;
        }
    }

    static boolean isPersonalContextHintSupported() {
        Boolean bool = personalContextHintSupportedForTesting;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Class.forName("android.service.personalcontext.hint.BundleHint$Builder");
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    static void setPersonalContextHintSupportedForTesting(Boolean bool) {
        personalContextHintSupportedForTesting = bool;
    }

    private static String readFlagName(Object obj) throws Throwable {
        Field field = FLAG_NAME_FIELDS.get(obj.getClass());
        if (field == null) {
            field = obj.getClass().getDeclaredField("a");
            if (field.getType() != String.class) {
                return null;
            }
            field.setAccessible(true);
            Field putIfAbsent = FLAG_NAME_FIELDS.putIfAbsent(obj.getClass(), field);
            if (putIfAbsent != null) {
                field = putIfAbsent;
            }
        }
        return (String) field.get(obj);
    }

    private static Set<Object> forcedSignals(ClassLoader classLoader) throws Throwable {
        Set<Object> set = FORCED_SIGNALS.get(classLoader);
        if (set != null) {
            return set;
        }
        Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
        for (String str : FORCED_SIGNAL_TARGET_SPECS) {
            int indexOf = str.indexOf(35);
            Field declaredField = Class.forName(str.substring(0, indexOf), false, classLoader).getDeclaredField(str.substring(indexOf + 1));
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            if (obj != null) {
                newSetFromMap.add(obj);
            }
        }
        Set<Object> unmodifiableSet = Collections.unmodifiableSet(newSetFromMap);
        Set<Object> putIfAbsent = FORCED_SIGNALS.putIfAbsent(classLoader, unmodifiableSet);
        return putIfAbsent == null ? unmodifiableSet : putIfAbsent;
    }

    static Context resolveContext() {
        Context context = applicationContext;
        if (context != null) {
            if (!CE_PREFERENCES_INITIALIZED.get()) {
                ensureDefaultPreferencesInitialized(context);
            }
            return context;
        }
        Context reflectedApplicationContext = reflectedApplicationContext("android.app.ActivityThread", "currentApplication");
        if (reflectedApplicationContext == null) {
            reflectedApplicationContext = reflectedApplicationContext("android.app.AppGlobals", "getInitialApplication");
        }
        if (reflectedApplicationContext != null) {
            applicationContext = reflectedApplicationContext;
            ensureDefaultPreferencesInitialized(reflectedApplicationContext);
        }
        return reflectedApplicationContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void ensureDefaultPreferencesInitialized(final Context context) {
        boolean z;
        UserManager userManager;
        if (context == null) {
            return;
        }
        if (!DPS_PREFERENCES_INITIALIZED.get()) {
            try {
                Context createDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext();
                if (createDeviceProtectedStorageContext != null) {
                    initializeDefaultPreferences(createDeviceProtectedStorageContext);
                    DPS_PREFERENCES_INITIALIZED.set(true);
                }
            } catch (Throwable th) {
            }
        }
        if (!CE_PREFERENCES_INITIALIZED.get()) {
            try {
                userManager = (UserManager) context.getSystemService("user");
            } catch (Throwable th2) {
                z = true;
            }
            if (userManager != null) {
                if (!userManager.isUserUnlocked()) {
                    z = false;
                    if (!z) {
                        try {
                            initializeDefaultPreferences(context);
                            CE_PREFERENCES_INITIALIZED.set(true);
                            return;
                        } catch (Throwable th3) {
                            return;
                        }
                    } else {
                        if (!UNLOCK_RECEIVER_REGISTERED.getAndSet(true)) {
                            try {
                                context.registerReceiver(new BroadcastReceiver() { // from class: com.akshaykadam.pixelboard.extension.writingtools.GboardAiWritingToolsRuntime.1
                                    @Override // android.content.BroadcastReceiver
                                    public void onReceive(Context context2, Intent intent) {
                                        try {
                                            GboardAiWritingToolsRuntime.initializeDefaultPreferences(context);
                                            GboardAiWritingToolsRuntime.CE_PREFERENCES_INITIALIZED.set(true);
                                            context.unregisterReceiver(this);
                                        } catch (Throwable th4) {
                                        }
                                    }
                                }, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                                return;
                            } catch (Throwable th4) {
                                UNLOCK_RECEIVER_REGISTERED.set(false);
                                return;
                            }
                        }
                        return;
                    }
                }
            }
            z = true;
            if (!z) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initializeDefaultPreferences(Context context) {
        String str;
        SharedPreferences.Editor editor;
        try {
            GboardAiWritingToolsSettings.ensureDefaults(context);
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
            if (defaultSharedPreferences.contains("pref_key_enable_emoji_suggestion")) {
                str = PREF_KEY_WRITING_TOOLS_OPT_IN;
                editor = null;
            } else {
                editor = defaultSharedPreferences.edit();
                str = PREF_KEY_WRITING_TOOLS_OPT_IN;
                editor.putBoolean("pref_key_enable_emoji_suggestion", true);
            }
            if (!defaultSharedPreferences.contains(FLAG_ENABLE_FAST_ACCESS_BAR)) {
                if (editor == null) {
                    editor = defaultSharedPreferences.edit();
                }
                editor.putBoolean(FLAG_ENABLE_FAST_ACCESS_BAR, true);
            }
            if (!defaultSharedPreferences.contains(FLAG_ENABLE_EMOJIFY)) {
                if (editor == null) {
                    editor = defaultSharedPreferences.edit();
                }
                editor.putBoolean(FLAG_ENABLE_EMOJIFY, true);
            }
            if (!defaultSharedPreferences.contains("spellchecker_enable_chips_ui") || !defaultSharedPreferences.getBoolean("spellchecker_enable_chips_ui", false)) {
                if (editor == null) {
                    editor = defaultSharedPreferences.edit();
                }
                editor.putBoolean("spellchecker_enable_chips_ui", true);
            }
            if (!defaultSharedPreferences.getBoolean("enable_mark_misspelled_words", false)) {
                if (editor == null) {
                    editor = defaultSharedPreferences.edit();
                }
                editor.putBoolean("enable_mark_misspelled_words", true);
            }
            if (!defaultSharedPreferences.contains("pref_key_enable_grammar_checker")) {
                if (editor == null) {
                    editor = defaultSharedPreferences.edit();
                }
                editor.putBoolean("pref_key_enable_grammar_checker", true);
            }
            if (!defaultSharedPreferences.contains("pref_key_auto_correction")) {
                if (editor == null) {
                    editor = defaultSharedPreferences.edit();
                }
                editor.putBoolean("pref_key_auto_correction", true);
            }
            if (!defaultSharedPreferences.contains("show_suggestion_strip")) {
                if (editor == null) {
                    editor = defaultSharedPreferences.edit();
                }
                editor.putBoolean("show_suggestion_strip", true);
            }
            if (!defaultSharedPreferences.contains(PREF_KEY_ENABLE_AUTO_PASTE_CHIPS)) {
                if (editor == null) {
                    editor = defaultSharedPreferences.edit();
                }
                editor.putBoolean(PREF_KEY_ENABLE_AUTO_PASTE_CHIPS, true);
            }
            if (!defaultSharedPreferences.contains(PREF_KEY_ENABLE_SCREENSHOT_IN_CLIPBOARD)) {
                if (editor == null) {
                    editor = defaultSharedPreferences.edit();
                }
                editor.putBoolean(PREF_KEY_ENABLE_SCREENSHOT_IN_CLIPBOARD, true);
            }
            if (!defaultSharedPreferences.contains("clipboard_screenshot_enabled_at_least_once")) {
                if (editor == null) {
                    editor = defaultSharedPreferences.edit();
                }
                editor.putBoolean("clipboard_screenshot_enabled_at_least_once", true);
            }
            if (!defaultSharedPreferences.contains(PREF_KEY_ENABLE_ENTITY_EXTRACTION)) {
                if (editor == null) {
                    editor = defaultSharedPreferences.edit();
                }
                editor.putBoolean(PREF_KEY_ENABLE_ENTITY_EXTRACTION, true);
            }
            if (!defaultSharedPreferences.contains(PREF_KEY_JARVIS_CONSENT_HISTORY)) {
                if (editor == null) {
                    editor = defaultSharedPreferences.edit();
                }
                editor.putString(PREF_KEY_JARVIS_CONSENT_HISTORY, "Granted (Form)");
            }
            String str2 = str;
            if (!defaultSharedPreferences.contains(str2)) {
                if (editor == null) {
                    editor = defaultSharedPreferences.edit();
                }
                editor.putBoolean(str2, true);
            }
            if (!defaultSharedPreferences.contains(PREF_KEY_WRITING_TOOLS_SCREEN_CONTEXT_OPT_IN)) {
                if (editor == null) {
                    editor = defaultSharedPreferences.edit();
                }
                editor.putBoolean(PREF_KEY_WRITING_TOOLS_SCREEN_CONTEXT_OPT_IN, true);
            }
            if (!defaultSharedPreferences.contains(PREF_KEY_WRITING_TOOLS_SCREEN_CONTEXT_OPT_IN_V1)) {
                if (editor == null) {
                    editor = defaultSharedPreferences.edit();
                }
                editor.putBoolean(PREF_KEY_WRITING_TOOLS_SCREEN_CONTEXT_OPT_IN_V1, true);
            }
            if (!defaultSharedPreferences.contains(PREF_KEY_WRITING_TOOLS_ENABLE_PI_OVERRIDE) || !defaultSharedPreferences.getBoolean(PREF_KEY_WRITING_TOOLS_ENABLE_PI_OVERRIDE, true)) {
                if (editor == null) {
                    editor = defaultSharedPreferences.edit();
                }
                editor.putBoolean(PREF_KEY_WRITING_TOOLS_ENABLE_PI_OVERRIDE, true);
            }
            if (editor != null) {
                editor.commit();
            }
        } catch (Throwable th) {
        }
    }

    static Context reflectedApplicationContext(String str, String str2) {
        try {
            Object invoke = Class.forName(str).getMethod(str2, new Class[0]).invoke(null, new Object[0]);
            if (!(invoke instanceof Context)) {
                return null;
            }
            Context context = (Context) invoke;
            Context applicationContext2 = context.getApplicationContext();
            return applicationContext2 == null ? context : applicationContext2;
        } catch (Throwable th) {
            return null;
        }
    }

    static String[] forcedSignalTargetSpecsForTesting() {
        return (String[]) FORCED_SIGNAL_TARGET_SPECS.clone();
    }

    private static String describe(Object obj) {
        if (obj == null) {
            return "null";
        }
        if ((obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof CharSequence)) {
            return obj.getClass().getSimpleName() + "(" + String.valueOf(obj) + ")";
        }
        return obj.getClass().getName();
    }

    private static void logLimited(AtomicInteger atomicInteger, String str) {
        logLimited(atomicInteger, str, null);
    }

    private static void logLimited(AtomicInteger atomicInteger, String str, Throwable th) {
        if (atomicInteger.incrementAndGet() <= 80) {
            safeLog(str, th);
        }
    }

    private static void safeLog(String str, Throwable th) {
        try {
            if (th == null) {
                Log.w(TAG, LOG_PREFIX + str);
            } else {
                Log.w(TAG, LOG_PREFIX + str, th);
            }
        } catch (Throwable th2) {
        }
    }

    static final class BackendDecision {
        final Long backendType;
        final Boolean hybridEnabled;
        final Boolean onDeviceProofreadEnabled;

        private BackendDecision(Long l, Boolean bool, Boolean bool2) {
            this.backendType = l;
            this.hybridEnabled = bool;
            this.onDeviceProofreadEnabled = bool2;
        }
    }
}
