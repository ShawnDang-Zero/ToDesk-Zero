/**
 * 键盘快捷键组合式函数
 * 
 * @author todoapp
 * @version 1.0.0
 * @since 2024-01-19
 */

import { onMounted, onUnmounted } from 'vue'

/**
 * 使用键盘快捷键
 * 
 * @param {Object} shortcuts 快捷键映射对象
 * @param {Object} options 选项配置
 */
export function useKeyboardShortcuts(shortcuts, options = {}) {
  const {
    preventDefault = true,
    stopPropagation = true,
    target = document
  } = options

  /**
   * 键盘事件处理函数
   * 
   * @param {KeyboardEvent} event 键盘事件
   */
  const handleKeydown = (event) => {
    // 检查是否在输入框中
    const activeElement = document.activeElement
    const isInputElement = activeElement && (
      activeElement.tagName === 'INPUT' ||
      activeElement.tagName === 'TEXTAREA' ||
      activeElement.contentEditable === 'true'
    )

    // 构建快捷键字符串
    let shortcutKey = ''
    
    if (event.ctrlKey || event.metaKey) {
      shortcutKey += 'Ctrl+'
    }
    if (event.altKey) {
      shortcutKey += 'Alt+'
    }
    if (event.shiftKey) {
      shortcutKey += 'Shift+'
    }
    
    // 添加主键
    if (event.code) {
      shortcutKey += event.code
    } else {
      shortcutKey += event.key
    }

    // 检查是否有匹配的快捷键
    const handler = shortcuts[shortcutKey] || shortcuts[event.code] || shortcuts[event.key]
    
    if (handler && typeof handler === 'function') {
      // 特殊处理：Escape键总是可以触发
      // Ctrl+K 在非输入框中可以触发
      // 其他快捷键只在非输入框中触发
      const canTrigger = 
        event.key === 'Escape' ||
        (shortcutKey === 'Ctrl+KeyK' && !isInputElement) ||
        (!isInputElement && !event.ctrlKey && !event.metaKey)

      if (canTrigger) {
        if (preventDefault) {
          event.preventDefault()
        }
        if (stopPropagation) {
          event.stopPropagation()
        }
        
        handler(event)
      }
    }
  }

  // 挂载时添加事件监听
  onMounted(() => {
    target.addEventListener('keydown', handleKeydown)
  })

  // 卸载时移除事件监听
  onUnmounted(() => {
    target.removeEventListener('keydown', handleKeydown)
  })

  return {
    handleKeydown
  }
}

/**
 * 预定义的快捷键常量
 */
export const SHORTCUTS = {
  // 功能快捷键
  NEW_TASK: 'KeyN',
  SEARCH: 'Ctrl+KeyK',
  ESCAPE: 'Escape',
  SAVE: 'Ctrl+KeyS',
  
  // 导航快捷键
  TODAY: 'KeyT',
  ALL_TASKS: 'KeyA',
  OVERDUE: 'KeyO',
  
  // 项目快捷键
  INBOX: 'Key1',
  WORK: 'Key2',
  PERSONAL: 'Key3',
  
  // 操作快捷键
  COMPLETE: 'Space',
  EDIT: 'KeyE',
  DELETE: 'Delete'
}

/**
 * 获取快捷键显示文本
 * 
 * @param {string} shortcut 快捷键
 * @returns {string} 显示文本
 */
export function getShortcutText(shortcut) {
  const isMac = navigator.platform.toUpperCase().indexOf('MAC') >= 0
  const cmdKey = isMac ? '⌘' : 'Ctrl'
  
  const keyMap = {
    'Ctrl+KeyK': `${cmdKey}+K`,
    'Ctrl+KeyS': `${cmdKey}+S`,
    'KeyN': 'N',
    'KeyT': 'T',
    'KeyA': 'A',
    'KeyO': 'O',
    'Key1': '1',
    'Key2': '2',
    'Key3': '3',
    'KeyE': 'E',
    'Space': 'Space',
    'Delete': 'Del',
    'Escape': 'Esc'
  }
  
  return keyMap[shortcut] || shortcut
}