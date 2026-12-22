<template>
  <div class="table-card">
    <div v-if="title || $slots.toolbar" class="table-card__header">
      <span v-if="title" class="table-card__title">{{ title }}</span>
      <div v-if="$slots.toolbar" class="table-card__toolbar">
        <slot name="toolbar" />
      </div>
    </div>
    <div v-if="$slots.batch" class="table-card__batch">
      <slot name="batch" />
    </div>
    <div class="table-card__body">
      <TableSkeleton v-if="skeleton" />
      <slot v-else />
    </div>
    <div v-if="$slots.pagination && !skeleton" class="table-card__footer">
      <slot name="pagination" />
    </div>
  </div>
</template>

<script setup lang="ts">
import { provide, toRef, type Ref } from 'vue'
import TableSkeleton from './TableSkeleton.vue'

const props = defineProps<{
  title?: string
  emptyText?: string
  /** 首屏骨架：true 时 body 渲染骨架屏替代 slot，footer 同步隐藏 */
  skeleton?: boolean
}>()

provide('itxinfeiSocialTableEmpty', {
  emptyText: toRef(props, 'emptyText') as Ref<string | undefined>,
})
</script>

<style scoped>
.table-card {
  background: var(--itxinfei-social-bg-card);
  border: 1px solid var(--itxinfei-social-border);
  border-radius: var(--itxinfei-social-radius-lg);
  padding: var(--itxinfei-social-space-4);
  box-shadow: var(--itxinfei-social-shadow-card);
}

.table-card__header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: var(--itxinfei-social-space-3);
}

.table-card__title {
  font-size: var(--itxinfei-social-font-size-md);
  font-weight: 600;
  color: var(--itxinfei-social-text-primary);
}

.table-card__toolbar {
  display: flex;
  align-items: center;
  gap: var(--itxinfei-social-space-2);
}

.table-card__batch {
  display: flex;
  align-items: center;
  gap: var(--itxinfei-social-space-2);
  margin-bottom: var(--itxinfei-social-space-3);
  padding: var(--itxinfei-social-space-2) var(--itxinfei-social-space-3);
  background: var(--itxinfei-social-primary-50);
  border-radius: var(--itxinfei-social-radius-sm);
}

.table-card__footer {
  display: flex;
  justify-content: flex-end;
  margin-top: var(--itxinfei-social-space-3);
}
</style>
