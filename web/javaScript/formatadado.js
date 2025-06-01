// FUNCOES PARA FORMATACAO DA ENTRADA DE DADOS DO USUARIO
// CPF: onkeypress="javascript: return fcpf(event);"
// CNPJ: onkeypress="javascript: return fcnpj(event);"
// DATA: onkeypress="javascript: return fdata(event);"
// ACEITA NUMERO: onkeypress="javascript: return AceitaNumero(event);"
// VALOR DECIMAL: onKeyPress="javascript: return(FormataValorDEC(this,'.',',',event));" 
// AUTO TAB: onKeyUp="javascript: return autoTab(this, 2, event);"
// COMPLETAR COM ZEROS: onBlur="javascript: return CompletaZeros(this, 4);"
// HORA: onkeypress="javascript: return fhora(event);"
// ====================================================================================


// FORMATA CPF NUM CAMPO
// Exemplo de utiliza��o na tag do campo: onkeypress="javascript: return fcpf(event);"
function fcpf(e) {
	var sMask = "0123456789";
	
	var KeyTyped;
	if (e.srcElement) KeyTyped = String.fromCharCode(e.keyCode); //IE5
	if (e.target) KeyTyped = String.fromCharCode(e.which); //NC5
	
	var targ;
	if (e.srcElement) targ = e.srcElement; //IE5
	if (e.target) targ = e.target; //NC5
	
	keyCount = targ.value.length;

	if (e.srcElement) keyCode = e.keyCode; //IE5
	if (e.target) keyCode = e.which; //NC5

	if (keyCode < 15) /* del, backspace and other movement characters are okay */ 
	{
		return true;
	} else if (sMask.indexOf(KeyTyped.toString()) == -1) 
	{
		return false;
	}
	
	keyEntered = KeyTyped;
	keyCount++;
	switch (keyCount) 
	{
	case 3:
		targ.value += keyEntered + ".";
		break;
	case 7:
		targ.value += keyEntered + ".";
		break;
	case 11:
		targ.value += keyEntered + "-";
		break;
	default:
		return true;
	}
	return false;
}


// FORMATA CNPJ NUM CAMPO
// Exemplo de utiliza��o na tag do campo: onkeypress="javascript: return fcnpj(event);"
function fcnpj(e) {
	var sMask = "0123456789";
	
	var KeyTyped;
	if (e.srcElement) KeyTyped = String.fromCharCode(e.keyCode); //IE5
	if (e.target) KeyTyped = String.fromCharCode(e.which); //NC5
	
	var targ;
	if (e.srcElement) targ = e.srcElement; //IE5
	if (e.target) targ = e.target; //NC5
	
	keyCount = targ.value.length;

	if (e.srcElement) keyCode = e.keyCode; //IE5
	if (e.target) keyCode = e.which; //NC5

	if (keyCode < 15) /* del, backspace and other movement characters are okay */ 
	{
		return true;
	} else if (sMask.indexOf(KeyTyped.toString()) == -1) 
	{
		return false;
	}
	
	keyEntered = KeyTyped;
	keyCount++;
	switch (keyCount) 
	{
	case 2:
		targ.value += keyEntered + ".";
		break;
	case 6:
		targ.value += keyEntered + ".";
		break;
	case 10:
		targ.value += keyEntered + "/";
		break;
	case 15:
		targ.value += keyEntered + "-";
		break;
	default:
		return true;
	}
	return false;
}


// FORMATA DATA NUM CAMPO
// Exemplo de utiliza��o na tag do campo: onkeypress="javascript: return fdata(event);"
function fdata(e) {
	var sMask = "0123456789";

	var KeyTyped;
	if (e.srcElement) KeyTyped = String.fromCharCode(e.keyCode); //IE5
	if (e.target) KeyTyped = String.fromCharCode(e.which); //NC5

	var targ;
	if (e.srcElement) targ = e.srcElement; //IE5
	if (e.target) targ = e.target; //NC5
	
	keyCount = targ.value.length;

	if (e.srcElement) keyCode = e.keyCode; //IE5
	if (e.target) keyCode = e.which; //NC5

	if (keyCode < 15) /* del, backspace and other movement characters are okay */ 
	{
		return true;
	} else if (sMask.indexOf(KeyTyped.toString()) == -1) 
	{
		return false;
	}
	
	keyEntered = KeyTyped;
	keyCount++;
	switch (keyCount) 
	{
	case 2:
		targ.value += keyEntered + "/";
		break;
	case 5:
		targ.value += keyEntered + "/";
		break;
	default:
		return true;
	}
	return false;
}

// SO ACEITA NUMERO NO CAMPO
//Exemplo: onKeyPress="javascript: return AceitaNumero(event);"
function AceitaNumero(e) {
	var strCheck = "0123456789";
	var tecla;
	var key;
	if (e.srcElement) tecla = e.keyCode; //IE5
	if (e.target) tecla = e.which; //NC5
	key = String.fromCharCode(tecla);
	if (tecla < 15) {
		return true; //movimento, tabs, etc
	} else {
		if (strCheck.indexOf(key) == -1) {
			return false;
		} else {
			return true;
		}
	}
}


//FORMATA ENTRADA COM DUAS CASAS DEPOIS DA VIRGULA
// Exemplo: onKeyPress="javascript: return(FormataValorDEC(this,'.',',',event));" 
// Par�metros: objeto, ponto de milhar, virgula de decimal, tecla
// Obs.: para alinhar � direita colocar isso no input: style="text-align:right"
function FormataValorDEC(fld, milSep, decSep, e) 
{
var sep = 0;
var key = '';
var i = j = 0;
var len = len2 = 0;
var strCheck = '0123456789';
var aux = aux2 = '';
var whichCode = (window.Event) ? e.which : e.keyCode;
if (whichCode < 15) 
    return true; // Enter
key = String.fromCharCode(whichCode); // Get key value from key code
if (strCheck.indexOf(key) == -1) 
    return false; // Not a valid key
len = fld.value.length;

for(i = 0; i < len; i++)
if ((fld.value.charAt(i) != '0') && (fld.value.charAt(i) != decSep)) 
    break;
aux = '';
for(; i < len; i++)
    if (strCheck.indexOf(fld.value.charAt(i))!=-1) aux += fld.value.charAt(i);
aux += key;
len = aux.length;
if (len == 0) 
    fld.value = '';
if (len == 1) 
    fld.value = '0'+ decSep + '0' + aux;
if (len == 2) 
    fld.value = '0'+ decSep + aux;
if (len > 2) 
    {
    aux2 = '';
    for (j = 0, i = len - 3; i >= 0; i--) 
        {
        if (j == 3) 
            {
            aux2 += milSep;
            j = 0;
            }
        aux2 += aux.charAt(i);
        j++;
        }
        fld.value = '';
        len2 = aux2.length;
        for (i = len2 - 1; i >= 0; i--)
            fld.value += aux2.charAt(i);
        fld.value += decSep + aux.substr(len - 2, len);
        
    }
    fld.value = fld.value;
return false;
}


//FUNCAO PARA MOVER O CURSOR PARA O PROXIMO CAMPO AUTOMATICAMENTE
//Exemplo: onKeyUp="javascript: return autoTab(this, 2, event);"
function autoTab(input, len, e) {
	var isNN = (navigator.appName.indexOf("Netscape") != -1);
	var keyCode = (isNN) ? e.which : e.keyCode; 
	var filter  = (isNN) ? [0,8,9] : [0,8,9,16,17,18,37,38,39,40,46];
	if (input.value.length >= len && !containsElement(filter,keyCode)) {
		if ( (keyCode >= 15) && (keyCode != 16) && ((keyCode < 35) || (keyCode > 40)) ) {
			input.value = input.value.slice(0, len);
			input.form[(getIndex(input)+1) % input.form.length].focus();
		}
	}
	
	function containsElement(arr, ele) {
		var found = false, index = 0;
		while(!found && index < arr.length) {
			if(arr[index] == ele) {
				found = true;
			} else {
				index++;
			}
		}
		return found;
	}
	
	function getIndex(input) {
		var index = -1, i = 0, found = false;
		while (i < input.form.length && index == -1) {
			if (input.form[i] == input) index = i;
			else i++;
		}
		return index;
	}
	
	return true;
}


//FUNCAO PARA COMPLETAR O CAMPO COM ZEROS AO SAIR DO MESMO
//Exemplo: onBlur="javascript: return CompletaZeros(this, 4);"
function CompletaZeros(objeto, qtd) {
	var i;       //auxiliar
	var t;       //tamanho do valor ja preenchido pelo usuario
	var d;       //diferenca entre a quantidade de zeros e o tamanho do valor ja preenchido (ex: 4 - 2)
	var retorno; //novo valor
	
	if (!(objeto.value == "")) {
		retorno = objeto.value;
		t = objeto.value.length;
		d = qtd - t;
		if (d > 0) {
			for (i = 1; i <= d; i++) retorno = "0" + retorno;
		}
		objeto.value = retorno;
	}
	return true;
}

// FORMATA HORA NUM CAMPO
// Exemplo de utiliza��o na tag do campo: onkeypress="javascript: return fhora(event);"
function f_hora(event)
 { 
	var KeyTyped;
	if (event.srcElement) KeyTyped = String.fromCharCode(event.keyCode); //IE5
	if (event.target) KeyTyped = String.fromCharCode(event.which); //NC5

	var targ;
	if (event.srcElement) targ = event.srcElement; //IE5
	if (event.target) targ = event.target; //NC5
	if (event.srcElement) keyCode = event.keyCode; //IE5
	if (event.target) keyCode = event.which; //NC5
	
    hrs = (targ.value.substring(0,2)); 
    min = (targ.value.substring(3,5));
	
	var myhora = ''; 
    myhora = myhora + targ.value; 
    if (myhora.length == 2)
	{ 
         myhora = myhora + ':'; 
         targ.value = myhora; 
    } 
	return true;
 } 


//Funcao que exibe a mascara conforme necessário
//Exemplo: onKeyPress="return Mascara(document.Form, 'telefone', '(99) 9999-9999', event);"
function mascara(objForm, strField, sMask, evtKeyPress) {
    var i, nCount, sValue, fldLen, mskLen,bolMask, sCod, nTecla;

    if(document.all) { // Internet Explorer
        nTecla = evtKeyPress.keyCode; }
    else if(document.layers) { // Nestcape
        nTecla = evtKeyPress.which;
    }

    sValue = objForm[strField].value;

    // Limpa todos os caracteres de formatação que já estiverem no campo.
    sValue = sValue.toString().replace( "-", "" );
    sValue = sValue.toString().replace( "-", "" );
    sValue = sValue.toString().replace( ".", "" );
    sValue = sValue.toString().replace( ".", "" );
    sValue = sValue.toString().replace( "/", "" );
    sValue = sValue.toString().replace( "/", "" );
    sValue = sValue.toString().replace( "(", "" );
    sValue = sValue.toString().replace( "(", "" );
    sValue = sValue.toString().replace( ")", "" );
    sValue = sValue.toString().replace( ")", "" );
    sValue = sValue.toString().replace( " ", "" );
    sValue = sValue.toString().replace( " ", "" );
    sValue = sValue.toString().replace( ":", "" );
    fldLen = sValue.length;
    mskLen = sMask.length;

    i = 0;
    nCount = 0;
    sCod = "";
    mskLen = fldLen;

    while (i <= mskLen) {
        bolMask = ((sMask.charAt(i) == "-") || (sMask.charAt(i) == ".") || (sMask.charAt(i) == "/"))
        bolMask = bolMask || ((sMask.charAt(i) == "(") || (sMask.charAt(i) == ")") || (sMask.charAt(i) == " "))
        bolMask = bolMask || (sMask.charAt(i) == ":")

        if (bolMask) {
            sCod += sMask.charAt(i);
            mskLen++; }
        else {
            sCod += sValue.charAt(nCount);
            nCount++;
        }

        i++;
    }

    objForm[strField].value = sCod;

    if (nTecla != 8) { // backspace
        if (sMask.charAt(i-1) == "9") { // apenas números...
            return ((nTecla > 47) && (nTecla < 58)); } // números de 0 a 9
        else { // qualquer caracter...
            return true;
        }
    }
    else {
        return true;
    }
}

function mascara2(src, mask){
    var i = src.value.length;
    var saida = mask.substring(1,2);
    var texto = mask.substring(i)
    if (texto.substring(0,1) != saida) {
        src.value += texto.substring(0,1);
    }
}


function fTelefone(element, e){
    if (e.keyCode != 8){
        length = element.value.length;
        if (length == 2){
            if (element.value.charAt(0)!="(")
                element.value = "(" + element.value + ")";
        }
        if (length == 3)
            if (element.value.charAt(0)=="(")
                element.value += ")";
        if (length == 8)
            element.value += "-";
    }
}



function fTel(objeto){
    if(objeto.value.length == 0)
        objeto.value = '(' + objeto.value;

    if(objeto.value.length == 3)
        objeto.value = objeto.value + ')';
    
    if(objeto.value.length == 4)
        objeto.value = objeto.value + ' ';

    if(objeto.value.length == 9)
        objeto.value = objeto.value + '-';
}

