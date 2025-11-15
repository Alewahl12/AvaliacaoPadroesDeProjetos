package questao4;

//Validadores Concretos

class ValidadorSchema extends ValidadorNFe {
    @Override protected boolean executarValidacao(NfeDocumento nfe) {
        return nfe.possuiSchemaValido;
    }
}

class ValidadorCertificado extends ValidadorNFe {
    @Override protected boolean executarValidacao(NfeDocumento nfe) {
        return true; // Simula OK
    }
}

class ValidadorRegrasFiscais extends ValidadorNFe {
    @Override protected boolean executarValidacao(NfeDocumento nfe) {
        // Condicional: Depende dos anteriores (garantido pela ordem da cadeia)
        return true;
    }
}

class ValidadorBancoDados extends ValidadorNFe {
    @Override protected boolean executarValidacao(NfeDocumento nfe) {
        System.out.println(">> DB: Inserindo registro NF-e...");
        return true;
    }

    @Override protected void rollback(NfeDocumento nfe) {
        System.out.println("<< ROLLBACK DB: Removendo registro NF-e devido a falha posterior.");
    }
}

class ValidadorSefaz extends ValidadorNFe {
    @Override protected boolean executarValidacao(NfeDocumento nfe) {
        // Simula falha na SEFAZ para testar o Rollback do DB
        System.out.println(">> SEFAZ: Consultando serviço...");
        return false; // Força erro
    }
}