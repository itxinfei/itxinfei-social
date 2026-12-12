<template>
  <div class="dash-panel">
    <div class="dash-panel__head">
      <div class="dash-panel__heading">
        <span class="dash-panel__title">{{ title }}</span>
        <span
          v-if="sub"
          class="dash-panel__sub"
        >{{ sub }}</span>
      </div>
      <div
        v-if="$slots.extra"
        class="dash-panel__extra"
      >
        <slot name="extra" />
      </div>
    </div>
    <div class="dash-panel__body">
      <slot />
    </div>
  </div>
</template>

<script setup lang="ts">
defineProps<{
  title: string
  sub?: string
}>()
</script>

<style scoped>
.dash-panel {
  display: flex;
  flex-direction: column;
  height: 100%;
  padding: var(--itxinfei-social-space-4);
  background: var(--itxinfei-social-bg-card);
  border: 1px solid var(--itxinfei-social-border);
  border-radius: var(--itxinfei-social-radius-lg);
}

.dash-panel__head {
  display: flex;
  align-items: flex-start;
  justify-content: space-between;
  gap: var(--itxinfei-social-space-3);
  margin-bottom: var(--itxinfei-social-space-3);
}

.dash-panel__heading {
  min-width: 0;
}

.dash-panel__title {
  font-size: var(--itxinfei-social-font-size-md);
  font-weight: 600;
  color: var(--itxinfei-social-text-primary);
}

.dash-panel__sub {
  display: block;
  margin-top: 2px;
  font-size: var(--itxinfei-social-font-size-xs);
  color: var(--itxinfei-social-text-secondary);
  font-variant-numeric: tabular-nums;
}

.dash-panel__extra {
  flex-shrink: 0;
}

.dash-panel__body {
  flex: 1;
  min-height: 0;
}

/* 窄屏：标题与右侧操作区纵向堆叠，操作区限宽后内部控件（如趋势切换 radio 组）
   才能获得可折行宽度，避免 flex-shrink:0 把内容撑出卡片右缘 */
@media (max-width: 767px) {
  .dash-panel__head {
    flex-direction: column;
    align-items: stretch;
  }

  .dash-panel__extra {
    width: 100%;
    min-width: 0;
    flex-shrink: 1;
  }
}
</style>
