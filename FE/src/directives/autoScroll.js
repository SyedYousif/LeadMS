const previousText = new WeakMap()
const previousVisibility = new WeakMap()

function isVisible(element) {
  const style = window.getComputedStyle(element)

  return (
    style.display !== 'none' &&
    style.visibility !== 'hidden' &&
    element.getClientRects().length > 0
  )
}

function scrollToElement(element) {
  requestAnimationFrame(() => {
    if (!isVisible(element)) return

    element.scrollIntoView({
      behavior: 'smooth',
      block: 'start',
      inline: 'nearest'
    })
  })
}

export default {
  mounted(element) {
    const text = element.textContent?.trim() || ''

    previousText.set(element, text)
    previousVisibility.set(element, isVisible(element))

    scrollToElement(element)
  },

  updated(element) {
    const currentText = element.textContent?.trim() || ''
    const currentlyVisible = isVisible(element)

    const textChanged =
      currentText !== previousText.get(element)

    const becameVisible =
      currentlyVisible && !previousVisibility.get(element)

    if (currentlyVisible && (textChanged || becameVisible)) {
      scrollToElement(element)
    }

    previousText.set(element, currentText)
    previousVisibility.set(element, currentlyVisible)
  },

  unmounted(element) {
    previousText.delete(element)
    previousVisibility.delete(element)
  }
}