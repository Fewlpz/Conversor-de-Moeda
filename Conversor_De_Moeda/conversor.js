    window.onload = function() {
            const btn = document.getElementById('convert-btn');
            const inputAmount = document.getElementById('amount');
            const selectFrom = document.getElementById('from');
            const selectTo = document.getElementById('to');
            const resultDiv = document.getElementById('result');

            btn.onclick = async function() {
                // Pegamos os valores apenas no momento do clique
                const val = inputAmount.value;
                const fromMoeda = selectFrom.value;
                const toMoeda = selectTo.value;

                if (!val || val <= 0) {
                    resultDiv.innerText = "⚠️ Digite um valor maior que zero";
                    resultDiv.className = 'error';
                    return;
    }

     resultDiv.innerText = "⏳ Consultando...";
                resultDiv.className = 'loading';
    
    try {
        // Por enquanto, vamos chamar a API diretamente para teste. 
        // No futuro, isso pode ser alterado para chamar o seu backend Java.
        const response = await fetch(`https://economia.awesomeapi.com.br/last/${fromMoeda}-${toMoeda}` );
        const data = await response.json();

        const pair = `${fromMoeda}${toMoeda}`;
        if (data[pair]) {
            const rate = data[pair].bid;
            const convertedValue = (val * rate).toFixed(2);
            resultDiv.innerText = `${val} ${fromMoeda} = ${convertedValue} ${toMoeda}`;
        } else {
            resultDiv.innerText = "Não foi possível obter a taxa de câmbio para as moedas selecionadas.";
        }
    } catch (error) {
        resultDiv.innerText = "Ocorreu um erro ao converter as moedas. Por favor, tente novamente.";
        console.error(error);
    }
}
        }

