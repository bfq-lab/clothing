const base = {
    url : "/fuzhuang6cap3d04/",
    getAssetUrl(path = '') {
        const baseUrl = (typeof window !== 'undefined' && this.url && this.url.startsWith('/'))
            ? `${window.location.origin}${this.url}`
            : this.url
        if (!path) return baseUrl
        if (/^(https?:|data:|blob:)/i.test(path)) return path
        if (path.startsWith('/')) return `${baseUrl}${path.replace(/^\//, '')}`
        return `${baseUrl}${path}`
    },
    getWsUrl(path = '') {
        const assetUrl = this.getAssetUrl()
        const wsBaseUrl = assetUrl.replace(/^http/i, 'ws')
        if (!path) return wsBaseUrl
        if (path.startsWith('/')) return `${wsBaseUrl}${path.replace(/^\//, '')}`
        return `${wsBaseUrl}${path}`
    }
}
export default base
