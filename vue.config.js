const { defineConfig } = require('@vue/cli-service');
const webpack = require('webpack');


module.exports = defineConfig({
  publicPath: 'auto',
  configureWebpack: {
    optimization: {
      splitChunks: false
    },
    plugins: [
      new webpack.container.ModuleFederationPlugin({
        name: 'GIN_UC50_EXP_TRD_IQ_INQ',
        filename: 'remote-entry.js',
        library: { type: 'var', name: 'GIN_UC50_EXP_TRD_IQ_INQ' },
        exposes: {
          './usecase': './src/UseCase/GIN_UC50_EXP_TRD_IQ_INQ/GIN_UC50_EXP_TRD_IQ_INQ.js'
        },
        
        shared:require('./shared.json')
     
      }),
      
    ],
    
    
  },
  transpileDependencies: true,
});
