module.exports = {
  devServer: {
    host: '0.0.0.0',
    port: 8082,
    hot: true,
    https: false,
    disableHostCheck: true,
    proxy: {
      '/fuzhuang6cap3d04': {
        target: 'http://localhost:8080/fuzhuang6cap3d04/',
        changeOrigin: true,
        secure: false,
        pathRewrite: {
          '^/fuzhuang6cap3d04': ''
        }
      }
    }
  }
}
