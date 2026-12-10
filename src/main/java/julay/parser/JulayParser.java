// Generated from JulayParser.g4 by ANTLR 4.13.2
package julay.parser;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class JulayParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		COMMA=1, DOT=2, COLON=3, LPAREN=4, RPAREN=5, LBRACK=6, RBRACK=7, LCURLY=8, 
		RCURLY=9, PARALLEL=10, TRUE=11, FALSE=12, AND=13, MODELS=14, OR=15, PROCFUN_ARROW=16, 
		NOT=17, TIMES=18, DIV=19, MOD=20, PLUS=21, MINUS=22, LT=23, LTE=24, GT=25, 
		GTE=26, EQ=27, NEQ=28, NIN=29, ASGN_EQ=30, IMPLIES=31, IFF=32, IF=33, 
		ELSE=34, LET=35, WHEN=36, IN=37, TO=38, ARROW=39, IMPORT=40, EXPORT=41, 
		TYPE=42, STATIC=43, PROC=44, COMPILE=45, SPEC=46, INVARIANT=47, FLUENT=48,
		ON=49, INITIALLY=50, FORALL=51, EXISTS=52, VAR=53, CONST=54, CONSTRUCTOR=55,
		TRANSITION=56, INTERNAL=57, SERVICE=58, CLIENT=59, GUARD=60, TRANSIT=61,
		ERROR=62, BEFORE=63, AFTER=64, FUN=65, RETURN=66, ALSO=67, WITH=68, THIS=69,
		INIT=70, UNSYNCED=71, REAL=72, INT=73, ID=74, STRING=75, WS=76, COMMENT=77,
		LINE_COMMENT=78;
	public static final int
		RULE_root = 0, RULE_import_stmt = 1, RULE_qualified_name = 2, RULE_name_id = 3, 
		RULE_decl = 4, RULE_typeExpr = 5, RULE_typeDomain = 6, RULE_typeAtom = 7, 
		RULE_typeArgs = 8, RULE_typeParams = 9, RULE_fun_decl = 10, RULE_proc = 11, 
		RULE_type_decl = 12, RULE_type_model = 13, RULE_fun_model = 14, RULE_compile_decl = 15, 
		RULE_spec = 16, RULE_composition_spec_item = 17, RULE_unsynced_decl = 18, 
		RULE_leaf_spec_item = 19, RULE_ag_spec = 20, RULE_assume_expr = 21, RULE_guarantee_expr = 22, 
		RULE_system_expr = 23, RULE_with_expr = 24, RULE_system_atom = 25, RULE_create_index_item = 26, 
		RULE_init_clause = 27, RULE_system_primary = 28, RULE_system_leaf = 29, 
		RULE_invariant_decl = 30, RULE_fluent_decl = 31, RULE_fluent_params = 32, 
		RULE_fluent_param = 33, RULE_fluent_item = 34, RULE_on_arg_list = 35, 
		RULE_on_arg = 36, RULE_fluent_target = 37, RULE_proc_body = 38, RULE_field = 39, 
		RULE_var = 40, RULE_constructor = 41, RULE_transition = 42, RULE_return_action = 43, 
		RULE_return_body = 44, RULE_args = 45, RULE_arg = 46, RULE_constructor_body = 47, 
		RULE_action_body = 48, RULE_action_let = 49, RULE_guard = 50, RULE_transit = 51, 
		RULE_error = 52, RULE_error_arm = 53, RULE_transit_stmt = 54, RULE_var_transit = 55, 
		RULE_before = 56, RULE_after = 57, RULE_call_stmt = 58, RULE_expr = 59, 
		RULE_when_subject_arm = 60, RULE_when_guard_arm = 61, RULE_when_pattern = 62, 
		RULE_proc_expr = 63, RULE_handler_ref = 64, RULE_literal = 65, RULE_index_expr = 66,
		RULE_method_prop_expr = 67, RULE_method_call = 68, RULE_fun_call = 69,
		RULE_call_arg = 70, RULE_lambda_expr = 71, RULE_record_literal = 72, RULE_record_field_assign = 73,
		RULE_field_access = 74;
	private static String[] makeRuleNames() {
		return new String[] {
			"root", "import_stmt", "qualified_name", "name_id", "decl", "typeExpr", 
			"typeDomain", "typeAtom", "typeArgs", "typeParams", "fun_decl", "proc", 
			"type_decl", "type_model", "fun_model", "compile_decl", "spec", "composition_spec_item", 
			"unsynced_decl", "leaf_spec_item", "ag_spec", "assume_expr", "guarantee_expr", 
			"system_expr", "with_expr", "system_atom", "create_index_item", "init_clause", 
			"system_primary", "system_leaf", "invariant_decl", "fluent_decl", "fluent_params", 
			"fluent_param", "fluent_item", "on_arg_list", "on_arg", "fluent_target", 
			"proc_body", "field", "var", "constructor", "transition", "return_action", 
			"return_body", "args", "arg", "constructor_body", "action_body", "action_let", 
			"guard", "transit", "error", "error_arm", "transit_stmt", "var_transit", 
			"before", "after", "call_stmt", "expr", "when_subject_arm", "when_guard_arm", 
			"when_pattern", "proc_expr", "handler_ref", "literal", "index_expr",
			"method_prop_expr", "method_call", "fun_call", "call_arg", "lambda_expr", 
			"record_literal", "record_field_assign", "field_access"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "','", "'.'", "':'", "'('", "')'", "'['", "']'", "'{'", "'}'", 
			"'||'", "'true'", "'false'", "'&'", "'|='", "'|'", "'~>'", "'~'", "'*'", 
			"'/'", "'%'", "'+'", "'-'", "'<'", "'<='", "'>'", "'>='", "'='", "'~='", 
			"'~in'", "':='", "'=>'", "'<=>'", "'if'", "'else'", "'let'", "'when'", 
			"'in'", "'to'", "'->'", "'import'", "'export'", "'type'", "'static'",
			"'proc'", "'compile'", "'spec'", "'invariant'", "'fluent'", "'on'", "'initially'",
			"'forall'", "'exists'", "'var'", "'const'", "'constructor'", "'transition'",
			"'internal'", "'service'", "'client'", "'guard'", "'transit'", "'error'",
			"'before'", "'after'", "'fun'", "'return'", "'also'", "'with'", "'this'",
			"'init'", "'unsynced'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "COMMA", "DOT", "COLON", "LPAREN", "RPAREN", "LBRACK", "RBRACK", 
			"LCURLY", "RCURLY", "PARALLEL", "TRUE", "FALSE", "AND", "MODELS", "OR", 
			"PROCFUN_ARROW", "NOT", "TIMES", "DIV", "MOD", "PLUS", "MINUS", "LT", 
			"LTE", "GT", "GTE", "EQ", "NEQ", "NIN", "ASGN_EQ", "IMPLIES", "IFF", 
			"IF", "ELSE", "LET", "WHEN", "IN", "TO", "ARROW", "IMPORT", "EXPORT", 
			"TYPE", "STATIC", "PROC", "COMPILE", "SPEC", "INVARIANT", "FLUENT", "ON",
			"INITIALLY", "FORALL", "EXISTS", "VAR", "CONST", "CONSTRUCTOR", "TRANSITION",
			"INTERNAL", "SERVICE", "CLIENT", "GUARD", "TRANSIT", "ERROR", "BEFORE",
			"AFTER", "FUN", "RETURN", "ALSO", "WITH", "THIS", "INIT", "UNSYNCED",
			"REAL", "INT", "ID", "STRING", "WS", "COMMENT", "LINE_COMMENT"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "JulayParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public JulayParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RootContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(JulayParser.EOF, 0); }
		public List<Import_stmtContext> import_stmt() {
			return getRuleContexts(Import_stmtContext.class);
		}
		public Import_stmtContext import_stmt(int i) {
			return getRuleContext(Import_stmtContext.class,i);
		}
		public List<DeclContext> decl() {
			return getRuleContexts(DeclContext.class);
		}
		public DeclContext decl(int i) {
			return getRuleContext(DeclContext.class,i);
		}
		public RootContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_root; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterRoot(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitRoot(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitRoot(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RootContext root() throws RecognitionException {
		RootContext _localctx = new RootContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_root);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(154);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 40)) & ~0x3f) == 0 && ((1L << (_la - 40)) & 33554943L) != 0)) {
				{
				setState(152);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case IMPORT:
					{
					setState(150);
					import_stmt();
					}
					break;
				case EXPORT:
				case TYPE:
				case STATIC:
				case PROC:
				case COMPILE:
				case SPEC:
				case INVARIANT:
				case FLUENT:
				case FUN:
					{
					setState(151);
					decl();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(156);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(157);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Import_stmtContext extends ParserRuleContext {
		public TerminalNode IMPORT() { return getToken(JulayParser.IMPORT, 0); }
		public Qualified_nameContext qualified_name() {
			return getRuleContext(Qualified_nameContext.class,0);
		}
		public Import_stmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_import_stmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterImport_stmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitImport_stmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitImport_stmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Import_stmtContext import_stmt() throws RecognitionException {
		Import_stmtContext _localctx = new Import_stmtContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_import_stmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(159);
			match(IMPORT);
			setState(160);
			qualified_name();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Qualified_nameContext extends ParserRuleContext {
		public List<Name_idContext> name_id() {
			return getRuleContexts(Name_idContext.class);
		}
		public Name_idContext name_id(int i) {
			return getRuleContext(Name_idContext.class,i);
		}
		public List<TerminalNode> DOT() { return getTokens(JulayParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(JulayParser.DOT, i);
		}
		public Qualified_nameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_qualified_name; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterQualified_name(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitQualified_name(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitQualified_name(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Qualified_nameContext qualified_name() throws RecognitionException {
		Qualified_nameContext _localctx = new Qualified_nameContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_qualified_name);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(162);
			name_id();
			setState(165);
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(163);
					match(DOT);
					setState(164);
					name_id();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(167);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Name_idContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode INTERNAL() { return getToken(JulayParser.INTERNAL, 0); }
		public TerminalNode SERVICE() { return getToken(JulayParser.SERVICE, 0); }
		public TerminalNode CLIENT() { return getToken(JulayParser.CLIENT, 0); }
		public TerminalNode STATIC() { return getToken(JulayParser.STATIC, 0); }
		public Name_idContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_name_id; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterName_id(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitName_id(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitName_id(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Name_idContext name_id() throws RecognitionException {
		Name_idContext _localctx = new Name_idContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_name_id);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(169);
			_la = _input.LA(1);
			if ( !(((((_la - 43)) & ~0x3f) == 0 && ((1L << (_la - 43)) & 2147598337L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclContext extends ParserRuleContext {
		public ProcContext proc() {
			return getRuleContext(ProcContext.class,0);
		}
		public TerminalNode EXPORT() { return getToken(JulayParser.EXPORT, 0); }
		public Type_declContext type_decl() {
			return getRuleContext(Type_declContext.class,0);
		}
		public Compile_declContext compile_decl() {
			return getRuleContext(Compile_declContext.class,0);
		}
		public SpecContext spec() {
			return getRuleContext(SpecContext.class,0);
		}
		public Invariant_declContext invariant_decl() {
			return getRuleContext(Invariant_declContext.class,0);
		}
		public Fluent_declContext fluent_decl() {
			return getRuleContext(Fluent_declContext.class,0);
		}
		public Fun_declContext fun_decl() {
			return getRuleContext(Fun_declContext.class,0);
		}
		public DeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_decl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclContext decl() throws RecognitionException {
		DeclContext _localctx = new DeclContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_decl);
		int _la;
		try {
			setState(196);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(172);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==EXPORT) {
					{
					setState(171);
					match(EXPORT);
					}
				}

				setState(174);
				proc();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(176);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==EXPORT) {
					{
					setState(175);
					match(EXPORT);
					}
				}

				setState(178);
				type_decl();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(179);
				compile_decl();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(181);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==EXPORT) {
					{
					setState(180);
					match(EXPORT);
					}
				}

				setState(183);
				spec();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(185);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==EXPORT) {
					{
					setState(184);
					match(EXPORT);
					}
				}

				setState(187);
				invariant_decl();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(189);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==EXPORT) {
					{
					setState(188);
					match(EXPORT);
					}
				}

				setState(191);
				fluent_decl();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(193);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==EXPORT) {
					{
					setState(192);
					match(EXPORT);
					}
				}

				setState(195);
				fun_decl();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeExprContext extends ParserRuleContext {
		public TypeDomainContext typeDomain() {
			return getRuleContext(TypeDomainContext.class,0);
		}
		public TypeExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterTypeExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitTypeExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitTypeExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeExprContext typeExpr() throws RecognitionException {
		TypeExprContext _localctx = new TypeExprContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_typeExpr);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(198);
			typeDomain();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeDomainContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(JulayParser.LPAREN, 0); }
		public List<TypeExprContext> typeExpr() {
			return getRuleContexts(TypeExprContext.class);
		}
		public TypeExprContext typeExpr(int i) {
			return getRuleContext(TypeExprContext.class,i);
		}
		public TerminalNode RPAREN() { return getToken(JulayParser.RPAREN, 0); }
		public List<TerminalNode> COMMA() { return getTokens(JulayParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JulayParser.COMMA, i);
		}
		public TypeAtomContext typeAtom() {
			return getRuleContext(TypeAtomContext.class,0);
		}
		public TypeDomainContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeDomain; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterTypeDomain(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitTypeDomain(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitTypeDomain(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeDomainContext typeDomain() throws RecognitionException {
		TypeDomainContext _localctx = new TypeDomainContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_typeDomain);
		int _la;
		try {
			setState(211);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(200);
				match(LPAREN);
				setState(201);
				typeExpr();
				setState(204);
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(202);
					match(COMMA);
					setState(203);
					typeExpr();
					}
					}
					setState(206);
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==COMMA );
				setState(208);
				match(RPAREN);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(210);
				typeAtom();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeAtomContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TypeArgsContext typeArgs() {
			return getRuleContext(TypeArgsContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(JulayParser.LPAREN, 0); }
		public TypeExprContext typeExpr() {
			return getRuleContext(TypeExprContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(JulayParser.RPAREN, 0); }
		public TypeAtomContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeAtom; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterTypeAtom(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitTypeAtom(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitTypeAtom(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeAtomContext typeAtom() throws RecognitionException {
		TypeAtomContext _localctx = new TypeAtomContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_typeAtom);
		int _la;
		try {
			setState(221);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(213);
				match(ID);
				setState(215);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==LT) {
					{
					setState(214);
					typeArgs();
					}
				}

				}
				break;
			case LPAREN:
				enterOuterAlt(_localctx, 2);
				{
				setState(217);
				match(LPAREN);
				setState(218);
				typeExpr();
				setState(219);
				match(RPAREN);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeArgsContext extends ParserRuleContext {
		public TerminalNode LT() { return getToken(JulayParser.LT, 0); }
		public List<TypeExprContext> typeExpr() {
			return getRuleContexts(TypeExprContext.class);
		}
		public TypeExprContext typeExpr(int i) {
			return getRuleContext(TypeExprContext.class,i);
		}
		public TerminalNode GT() { return getToken(JulayParser.GT, 0); }
		public List<TerminalNode> COMMA() { return getTokens(JulayParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JulayParser.COMMA, i);
		}
		public TypeArgsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeArgs; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterTypeArgs(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitTypeArgs(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitTypeArgs(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeArgsContext typeArgs() throws RecognitionException {
		TypeArgsContext _localctx = new TypeArgsContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_typeArgs);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(223);
			match(LT);
			setState(224);
			typeExpr();
			setState(229);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(225);
				match(COMMA);
				setState(226);
				typeExpr();
				}
				}
				setState(231);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(232);
			match(GT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeParamsContext extends ParserRuleContext {
		public TerminalNode LT() { return getToken(JulayParser.LT, 0); }
		public List<TerminalNode> ID() { return getTokens(JulayParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(JulayParser.ID, i);
		}
		public TerminalNode GT() { return getToken(JulayParser.GT, 0); }
		public List<TerminalNode> COMMA() { return getTokens(JulayParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JulayParser.COMMA, i);
		}
		public TypeParamsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_typeParams; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterTypeParams(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitTypeParams(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitTypeParams(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeParamsContext typeParams() throws RecognitionException {
		TypeParamsContext _localctx = new TypeParamsContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_typeParams);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(234);
			match(LT);
			setState(235);
			match(ID);
			setState(240);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(236);
				match(COMMA);
				setState(237);
				match(ID);
				}
				}
				setState(242);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(243);
			match(GT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Fun_declContext extends ParserRuleContext {
		public TerminalNode FUN() { return getToken(JulayParser.FUN, 0); }
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public ArgsContext args() {
			return getRuleContext(ArgsContext.class,0);
		}
		public TerminalNode COLON() { return getToken(JulayParser.COLON, 0); }
		public TypeExprContext typeExpr() {
			return getRuleContext(TypeExprContext.class,0);
		}
		public TerminalNode EQ() { return getToken(JulayParser.EQ, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TypeParamsContext typeParams() {
			return getRuleContext(TypeParamsContext.class,0);
		}
		public Fun_declContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fun_decl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterFun_decl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitFun_decl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitFun_decl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Fun_declContext fun_decl() throws RecognitionException {
		Fun_declContext _localctx = new Fun_declContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_fun_decl);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(245);
			match(FUN);
			setState(246);
			match(ID);
			setState(248);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LT) {
				{
				setState(247);
				typeParams();
				}
			}

			setState(250);
			args();
			setState(251);
			match(COLON);
			setState(252);
			typeExpr();
			setState(253);
			match(EQ);
			setState(254);
			expr(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProcContext extends ParserRuleContext {
		public TerminalNode PROC() { return getToken(JulayParser.PROC, 0); }
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode LCURLY() { return getToken(JulayParser.LCURLY, 0); }
		public TerminalNode RCURLY() { return getToken(JulayParser.RCURLY, 0); }
		public TerminalNode STATIC() { return getToken(JulayParser.STATIC, 0); }
		public List<Proc_bodyContext> proc_body() {
			return getRuleContexts(Proc_bodyContext.class);
		}
		public Proc_bodyContext proc_body(int i) {
			return getRuleContext(Proc_bodyContext.class,i);
		}
		public TerminalNode ASGN_EQ() { return getToken(JulayParser.ASGN_EQ, 0); }
		public Proc_exprContext proc_expr() {
			return getRuleContext(Proc_exprContext.class,0);
		}
		public ProcContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_proc; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterProc(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitProc(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitProc(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProcContext proc() throws RecognitionException {
		ProcContext _localctx = new ProcContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_proc);
		int _la;
		try {
			setState(273);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(257);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==STATIC) {
					{
					setState(256);
					match(STATIC);
					}
				}

				setState(259);
				match(PROC);
				setState(260);
				match(ID);
				setState(261);
				match(LCURLY);
				setState(265);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (((((_la - 53)) & ~0x3f) == 0 && ((1L << (_la - 53)) & 8319L) != 0)) {
					{
					{
					setState(262);
					proc_body();
					}
					}
					setState(267);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(268);
				match(RCURLY);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(269);
				match(PROC);
				setState(270);
				match(ID);
				setState(271);
				match(ASGN_EQ);
				setState(272);
				proc_expr(0);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Type_declContext extends ParserRuleContext {
		public TerminalNode TYPE() { return getToken(JulayParser.TYPE, 0); }
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode LCURLY() { return getToken(JulayParser.LCURLY, 0); }
		public TerminalNode RCURLY() { return getToken(JulayParser.RCURLY, 0); }
		public TypeParamsContext typeParams() {
			return getRuleContext(TypeParamsContext.class,0);
		}
		public List<FieldContext> field() {
			return getRuleContexts(FieldContext.class);
		}
		public FieldContext field(int i) {
			return getRuleContext(FieldContext.class,i);
		}
		public TerminalNode ASGN_EQ() { return getToken(JulayParser.ASGN_EQ, 0); }
		public TypeExprContext typeExpr() {
			return getRuleContext(TypeExprContext.class,0);
		}
		public Type_declContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_decl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterType_decl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitType_decl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitType_decl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Type_declContext type_decl() throws RecognitionException {
		Type_declContext _localctx = new Type_declContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_type_decl);
		int _la;
		try {
			setState(294);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,22,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(275);
				match(TYPE);
				setState(276);
				match(ID);
				setState(278);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==LT) {
					{
					setState(277);
					typeParams();
					}
				}

				setState(280);
				match(LCURLY);
				setState(284);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==ID) {
					{
					{
					setState(281);
					field();
					}
					}
					setState(286);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(287);
				match(RCURLY);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(288);
				match(TYPE);
				setState(289);
				match(ID);
				setState(290);
				match(ASGN_EQ);
				setState(291);
				typeExpr();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(292);
				match(TYPE);
				setState(293);
				match(ID);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Type_modelContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode ASGN_EQ() { return getToken(JulayParser.ASGN_EQ, 0); }
		public TerminalNode LCURLY() { return getToken(JulayParser.LCURLY, 0); }
		public List<LiteralContext> literal() {
			return getRuleContexts(LiteralContext.class);
		}
		public LiteralContext literal(int i) {
			return getRuleContext(LiteralContext.class,i);
		}
		public TerminalNode RCURLY() { return getToken(JulayParser.RCURLY, 0); }
		public List<TerminalNode> COMMA() { return getTokens(JulayParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JulayParser.COMMA, i);
		}
		public Type_modelContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type_model; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterType_model(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitType_model(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitType_model(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Type_modelContext type_model() throws RecognitionException {
		Type_modelContext _localctx = new Type_modelContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_type_model);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(296);
			match(ID);
			setState(297);
			match(ASGN_EQ);
			setState(298);
			match(LCURLY);
			setState(299);
			literal();
			setState(304);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(300);
				match(COMMA);
				setState(301);
				literal();
				}
				}
				setState(306);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(307);
			match(RCURLY);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Fun_modelContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode ASGN_EQ() { return getToken(JulayParser.ASGN_EQ, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public Fun_modelContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fun_model; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterFun_model(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitFun_model(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitFun_model(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Fun_modelContext fun_model() throws RecognitionException {
		Fun_modelContext _localctx = new Fun_modelContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_fun_model);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(309);
			match(ID);
			setState(310);
			match(ASGN_EQ);
			setState(311);
			expr(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Compile_declContext extends ParserRuleContext {
		public TerminalNode COMPILE() { return getToken(JulayParser.COMPILE, 0); }
		public List<TerminalNode> ID() { return getTokens(JulayParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(JulayParser.ID, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JulayParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JulayParser.COMMA, i);
		}
		public Compile_declContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_compile_decl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterCompile_decl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitCompile_decl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitCompile_decl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Compile_declContext compile_decl() throws RecognitionException {
		Compile_declContext _localctx = new Compile_declContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_compile_decl);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(313);
			match(COMPILE);
			setState(314);
			match(ID);
			setState(319);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(315);
				match(COMMA);
				setState(316);
				match(ID);
				}
				}
				setState(321);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SpecContext extends ParserRuleContext {
		public TerminalNode SPEC() { return getToken(JulayParser.SPEC, 0); }
		public List<TerminalNode> ID() { return getTokens(JulayParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(JulayParser.ID, i);
		}
		public TerminalNode LCURLY() { return getToken(JulayParser.LCURLY, 0); }
		public TerminalNode RCURLY() { return getToken(JulayParser.RCURLY, 0); }
		public TerminalNode STATIC() { return getToken(JulayParser.STATIC, 0); }
		public TerminalNode LBRACK() { return getToken(JulayParser.LBRACK, 0); }
		public TerminalNode COLON() { return getToken(JulayParser.COLON, 0); }
		public TypeExprContext typeExpr() {
			return getRuleContext(TypeExprContext.class,0);
		}
		public TerminalNode RBRACK() { return getToken(JulayParser.RBRACK, 0); }
		public List<Leaf_spec_itemContext> leaf_spec_item() {
			return getRuleContexts(Leaf_spec_itemContext.class);
		}
		public Leaf_spec_itemContext leaf_spec_item(int i) {
			return getRuleContext(Leaf_spec_itemContext.class,i);
		}
		public TerminalNode ASGN_EQ() { return getToken(JulayParser.ASGN_EQ, 0); }
		public TerminalNode MODELS() { return getToken(JulayParser.MODELS, 0); }
		public Ag_specContext ag_spec() {
			return getRuleContext(Ag_specContext.class,0);
		}
		public List<Composition_spec_itemContext> composition_spec_item() {
			return getRuleContexts(Composition_spec_itemContext.class);
		}
		public Composition_spec_itemContext composition_spec_item(int i) {
			return getRuleContext(Composition_spec_itemContext.class,i);
		}
		public System_exprContext system_expr() {
			return getRuleContext(System_exprContext.class,0);
		}
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public SpecContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_spec; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterSpec(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitSpec(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitSpec(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SpecContext spec() throws RecognitionException {
		SpecContext _localctx = new SpecContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_spec);
		int _la;
		try {
			setState(403);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,36,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(323);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==STATIC) {
					{
					setState(322);
					match(STATIC);
					}
				}

				setState(325);
				match(SPEC);
				setState(326);
				match(ID);
				setState(333);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==LBRACK) {
					{
					setState(327);
					match(LBRACK);
					setState(328);
					match(ID);
					setState(329);
					match(COLON);
					setState(330);
					typeExpr();
					setState(331);
					match(RBRACK);
					}
				}

				setState(335);
				match(LCURLY);
				setState(339);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (((((_la - 53)) & ~0x3f) == 0 && ((1L << (_la - 53)) & 2105471L) != 0)) {
					{
					{
					setState(336);
					leaf_spec_item();
					}
					}
					setState(341);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(342);
				match(RCURLY);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(343);
				match(SPEC);
				setState(344);
				match(ID);
				setState(345);
				match(ASGN_EQ);
				setState(346);
				match(ID);
				setState(347);
				match(MODELS);
				setState(348);
				ag_spec();
				setState(357);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==LCURLY) {
					{
					setState(349);
					match(LCURLY);
					setState(353);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (((((_la - 70)) & ~0x3f) == 0 && ((1L << (_la - 70)) & 19L) != 0)) {
						{
						{
						setState(350);
						composition_spec_item();
						}
						}
						setState(355);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(356);
					match(RCURLY);
					}
				}

				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(359);
				match(SPEC);
				setState(360);
				match(ID);
				setState(361);
				match(ASGN_EQ);
				setState(362);
				ag_spec();
				setState(371);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==LCURLY) {
					{
					setState(363);
					match(LCURLY);
					setState(367);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (((((_la - 70)) & ~0x3f) == 0 && ((1L << (_la - 70)) & 19L) != 0)) {
						{
						{
						setState(364);
						composition_spec_item();
						}
						}
						setState(369);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(370);
					match(RCURLY);
					}
				}

				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(373);
				match(SPEC);
				setState(374);
				match(ID);
				setState(375);
				match(ASGN_EQ);
				setState(376);
				system_expr(0);
				setState(377);
				match(MODELS);
				setState(378);
				expr(0);
				setState(387);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==LCURLY) {
					{
					setState(379);
					match(LCURLY);
					setState(383);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (((((_la - 70)) & ~0x3f) == 0 && ((1L << (_la - 70)) & 19L) != 0)) {
						{
						{
						setState(380);
						composition_spec_item();
						}
						}
						setState(385);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(386);
					match(RCURLY);
					}
				}

				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(389);
				match(SPEC);
				setState(390);
				match(ID);
				setState(391);
				match(ASGN_EQ);
				setState(392);
				system_expr(0);
				setState(401);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==LCURLY) {
					{
					setState(393);
					match(LCURLY);
					setState(397);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (((((_la - 70)) & ~0x3f) == 0 && ((1L << (_la - 70)) & 19L) != 0)) {
						{
						{
						setState(394);
						composition_spec_item();
						}
						}
						setState(399);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(400);
					match(RCURLY);
					}
				}

				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Composition_spec_itemContext extends ParserRuleContext {
		public Unsynced_declContext unsynced_decl() {
			return getRuleContext(Unsynced_declContext.class,0);
		}
		public Create_index_itemContext create_index_item() {
			return getRuleContext(Create_index_itemContext.class,0);
		}
		public Composition_spec_itemContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_composition_spec_item; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterComposition_spec_item(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitComposition_spec_item(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitComposition_spec_item(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Composition_spec_itemContext composition_spec_item() throws RecognitionException {
		Composition_spec_itemContext _localctx = new Composition_spec_itemContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_composition_spec_item);
		try {
			setState(407);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case UNSYNCED:
				enterOuterAlt(_localctx, 1);
				{
				setState(405);
				unsynced_decl();
				}
				break;
			case INIT:
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(406);
				create_index_item();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Unsynced_declContext extends ParserRuleContext {
		public TerminalNode UNSYNCED() { return getToken(JulayParser.UNSYNCED, 0); }
		public List<TerminalNode> ID() { return getTokens(JulayParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(JulayParser.ID, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JulayParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JulayParser.COMMA, i);
		}
		public Unsynced_declContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_unsynced_decl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterUnsynced_decl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitUnsynced_decl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitUnsynced_decl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Unsynced_declContext unsynced_decl() throws RecognitionException {
		Unsynced_declContext _localctx = new Unsynced_declContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_unsynced_decl);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(409);
			match(UNSYNCED);
			setState(410);
			match(ID);
			setState(415);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(411);
				match(COMMA);
				setState(412);
				match(ID);
				}
				}
				setState(417);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Leaf_spec_itemContext extends ParserRuleContext {
		public Proc_bodyContext proc_body() {
			return getRuleContext(Proc_bodyContext.class,0);
		}
		public Type_modelContext type_model() {
			return getRuleContext(Type_modelContext.class,0);
		}
		public Fun_modelContext fun_model() {
			return getRuleContext(Fun_modelContext.class,0);
		}
		public Leaf_spec_itemContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_leaf_spec_item; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterLeaf_spec_item(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitLeaf_spec_item(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitLeaf_spec_item(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Leaf_spec_itemContext leaf_spec_item() throws RecognitionException {
		Leaf_spec_itemContext _localctx = new Leaf_spec_itemContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_leaf_spec_item);
		try {
			setState(421);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,39,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(418);
				proc_body();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(419);
				type_model();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(420);
				fun_model();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Ag_specContext extends ParserRuleContext {
		public List<TerminalNode> LT() { return getTokens(JulayParser.LT); }
		public TerminalNode LT(int i) {
			return getToken(JulayParser.LT, i);
		}
		public Assume_exprContext assume_expr() {
			return getRuleContext(Assume_exprContext.class,0);
		}
		public List<TerminalNode> GT() { return getTokens(JulayParser.GT); }
		public TerminalNode GT(int i) {
			return getToken(JulayParser.GT, i);
		}
		public System_exprContext system_expr() {
			return getRuleContext(System_exprContext.class,0);
		}
		public Guarantee_exprContext guarantee_expr() {
			return getRuleContext(Guarantee_exprContext.class,0);
		}
		public Ag_specContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ag_spec; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterAg_spec(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitAg_spec(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitAg_spec(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Ag_specContext ag_spec() throws RecognitionException {
		Ag_specContext _localctx = new Ag_specContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_ag_spec);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(423);
			match(LT);
			setState(424);
			assume_expr();
			setState(425);
			match(GT);
			setState(426);
			system_expr(0);
			setState(427);
			match(LT);
			setState(428);
			guarantee_expr();
			setState(429);
			match(GT);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Assume_exprContext extends ParserRuleContext {
		public TerminalNode TRUE() { return getToken(JulayParser.TRUE, 0); }
		public TerminalNode COMMA() { return getToken(JulayParser.COMMA, 0); }
		public List<TerminalNode> ID() { return getTokens(JulayParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(JulayParser.ID, i);
		}
		public System_exprContext system_expr() {
			return getRuleContext(System_exprContext.class,0);
		}
		public Assume_exprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assume_expr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterAssume_expr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitAssume_expr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitAssume_expr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Assume_exprContext assume_expr() throws RecognitionException {
		Assume_exprContext _localctx = new Assume_exprContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_assume_expr);
		int _la;
		try {
			setState(440);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,41,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(431);
				match(TRUE);
				setState(434);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(432);
					match(COMMA);
					setState(433);
					match(ID);
					}
				}

				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(436);
				match(ID);
				setState(437);
				match(COMMA);
				setState(438);
				match(ID);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(439);
				system_expr(0);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Guarantee_exprContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(JulayParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(JulayParser.ID, i);
		}
		public TerminalNode COMMA() { return getToken(JulayParser.COMMA, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public Guarantee_exprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_guarantee_expr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterGuarantee_expr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitGuarantee_expr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitGuarantee_expr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Guarantee_exprContext guarantee_expr() throws RecognitionException {
		Guarantee_exprContext _localctx = new Guarantee_exprContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_guarantee_expr);
		try {
			setState(446);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,42,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(442);
				match(ID);
				setState(443);
				match(COMMA);
				setState(444);
				match(ID);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(445);
				expr(0);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class System_exprContext extends ParserRuleContext {
		public With_exprContext with_expr() {
			return getRuleContext(With_exprContext.class,0);
		}
		public System_atomContext system_atom() {
			return getRuleContext(System_atomContext.class,0);
		}
		public List<System_exprContext> system_expr() {
			return getRuleContexts(System_exprContext.class);
		}
		public System_exprContext system_expr(int i) {
			return getRuleContext(System_exprContext.class,i);
		}
		public TerminalNode PARALLEL() { return getToken(JulayParser.PARALLEL, 0); }
		public System_exprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_system_expr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterSystem_expr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitSystem_expr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitSystem_expr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final System_exprContext system_expr() throws RecognitionException {
		return system_expr(0);
	}

	private System_exprContext system_expr(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		System_exprContext _localctx = new System_exprContext(_ctx, _parentState);
		System_exprContext _prevctx = _localctx;
		int _startState = 46;
		enterRecursionRule(_localctx, 46, RULE_system_expr, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(451);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case WITH:
				{
				setState(449);
				with_expr();
				}
				break;
			case LPAREN:
			case STATIC:
			case INTERNAL:
			case SERVICE:
			case CLIENT:
			case ID:
				{
				setState(450);
				system_atom();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(458);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,44,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new System_exprContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_system_expr);
					setState(453);
					if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
					setState(454);
					match(PARALLEL);
					setState(455);
					system_expr(4);
					}
					} 
				}
				setState(460);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,44,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class With_exprContext extends ParserRuleContext {
		public TerminalNode WITH() { return getToken(JulayParser.WITH, 0); }
		public TerminalNode LPAREN() { return getToken(JulayParser.LPAREN, 0); }
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode COLON() { return getToken(JulayParser.COLON, 0); }
		public TypeExprContext typeExpr() {
			return getRuleContext(TypeExprContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(JulayParser.RPAREN, 0); }
		public TerminalNode LCURLY() { return getToken(JulayParser.LCURLY, 0); }
		public System_exprContext system_expr() {
			return getRuleContext(System_exprContext.class,0);
		}
		public TerminalNode RCURLY() { return getToken(JulayParser.RCURLY, 0); }
		public With_exprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_with_expr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterWith_expr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitWith_expr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitWith_expr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final With_exprContext with_expr() throws RecognitionException {
		With_exprContext _localctx = new With_exprContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_with_expr);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(461);
			match(WITH);
			setState(462);
			match(LPAREN);
			setState(463);
			match(ID);
			setState(464);
			match(COLON);
			setState(465);
			typeExpr();
			setState(466);
			match(RPAREN);
			setState(467);
			match(LCURLY);
			setState(468);
			system_expr(0);
			setState(469);
			match(RCURLY);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class System_atomContext extends ParserRuleContext {
		public System_primaryContext system_primary() {
			return getRuleContext(System_primaryContext.class,0);
		}
		public TerminalNode LBRACK() { return getToken(JulayParser.LBRACK, 0); }
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode COLON() { return getToken(JulayParser.COLON, 0); }
		public TypeExprContext typeExpr() {
			return getRuleContext(TypeExprContext.class,0);
		}
		public TerminalNode RBRACK() { return getToken(JulayParser.RBRACK, 0); }
		public TerminalNode LCURLY() { return getToken(JulayParser.LCURLY, 0); }
		public TerminalNode RCURLY() { return getToken(JulayParser.RCURLY, 0); }
		public List<Create_index_itemContext> create_index_item() {
			return getRuleContexts(Create_index_itemContext.class);
		}
		public Create_index_itemContext create_index_item(int i) {
			return getRuleContext(Create_index_itemContext.class,i);
		}
		public System_atomContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_system_atom; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterSystem_atom(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitSystem_atom(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitSystem_atom(this);
			else return visitor.visitChildren(this);
		}
	}

	public final System_atomContext system_atom() throws RecognitionException {
		System_atomContext _localctx = new System_atomContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_system_atom);
		int _la;
		try {
			setState(493);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,47,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(471);
				system_primary();
				setState(472);
				match(LBRACK);
				setState(473);
				match(ID);
				setState(474);
				match(COLON);
				setState(475);
				typeExpr();
				setState(476);
				match(RBRACK);
				setState(485);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,46,_ctx) ) {
				case 1:
					{
					setState(477);
					match(LCURLY);
					setState(481);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==INIT || _la==ID) {
						{
						{
						setState(478);
						create_index_item();
						}
						}
						setState(483);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(484);
					match(RCURLY);
					}
					break;
				}
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(487);
				system_primary();
				setState(488);
				match(LBRACK);
				setState(489);
				match(ID);
				setState(490);
				match(RBRACK);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(492);
				system_primary();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Create_index_itemContext extends ParserRuleContext {
		public Init_clauseContext init_clause() {
			return getRuleContext(Init_clauseContext.class,0);
		}
		public Type_modelContext type_model() {
			return getRuleContext(Type_modelContext.class,0);
		}
		public Fun_modelContext fun_model() {
			return getRuleContext(Fun_modelContext.class,0);
		}
		public Create_index_itemContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_create_index_item; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterCreate_index_item(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitCreate_index_item(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitCreate_index_item(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Create_index_itemContext create_index_item() throws RecognitionException {
		Create_index_itemContext _localctx = new Create_index_itemContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_create_index_item);
		try {
			setState(498);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,48,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(495);
				init_clause();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(496);
				type_model();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(497);
				fun_model();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Init_clauseContext extends ParserRuleContext {
		public TerminalNode INIT() { return getToken(JulayParser.INIT, 0); }
		public TerminalNode COLON() { return getToken(JulayParser.COLON, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public Init_clauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_init_clause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterInit_clause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitInit_clause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitInit_clause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Init_clauseContext init_clause() throws RecognitionException {
		Init_clauseContext _localctx = new Init_clauseContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_init_clause);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(500);
			match(INIT);
			setState(501);
			match(COLON);
			setState(502);
			expr(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class System_primaryContext extends ParserRuleContext {
		public System_leafContext system_leaf() {
			return getRuleContext(System_leafContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(JulayParser.LPAREN, 0); }
		public System_exprContext system_expr() {
			return getRuleContext(System_exprContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(JulayParser.RPAREN, 0); }
		public System_primaryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_system_primary; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterSystem_primary(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitSystem_primary(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitSystem_primary(this);
			else return visitor.visitChildren(this);
		}
	}

	public final System_primaryContext system_primary() throws RecognitionException {
		System_primaryContext _localctx = new System_primaryContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_system_primary);
		try {
			setState(509);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case STATIC:
			case INTERNAL:
			case SERVICE:
			case CLIENT:
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(504);
				system_leaf();
				}
				break;
			case LPAREN:
				enterOuterAlt(_localctx, 2);
				{
				setState(505);
				match(LPAREN);
				setState(506);
				system_expr(0);
				setState(507);
				match(RPAREN);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class System_leafContext extends ParserRuleContext {
		public Qualified_nameContext qualified_name() {
			return getRuleContext(Qualified_nameContext.class,0);
		}
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public System_leafContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_system_leaf; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterSystem_leaf(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitSystem_leaf(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitSystem_leaf(this);
			else return visitor.visitChildren(this);
		}
	}

	public final System_leafContext system_leaf() throws RecognitionException {
		System_leafContext _localctx = new System_leafContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_system_leaf);
		try {
			setState(513);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,50,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(511);
				qualified_name();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(512);
				match(ID);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Invariant_declContext extends ParserRuleContext {
		public TerminalNode INVARIANT() { return getToken(JulayParser.INVARIANT, 0); }
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode ASGN_EQ() { return getToken(JulayParser.ASGN_EQ, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public Invariant_declContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_invariant_decl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterInvariant_decl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitInvariant_decl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitInvariant_decl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Invariant_declContext invariant_decl() throws RecognitionException {
		Invariant_declContext _localctx = new Invariant_declContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_invariant_decl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(515);
			match(INVARIANT);
			setState(516);
			match(ID);
			setState(517);
			match(ASGN_EQ);
			setState(518);
			expr(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Fluent_declContext extends ParserRuleContext {
		public TerminalNode FLUENT() { return getToken(JulayParser.FLUENT, 0); }
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode LCURLY() { return getToken(JulayParser.LCURLY, 0); }
		public TerminalNode RCURLY() { return getToken(JulayParser.RCURLY, 0); }
		public Fluent_paramsContext fluent_params() {
			return getRuleContext(Fluent_paramsContext.class,0);
		}
		public List<Fluent_itemContext> fluent_item() {
			return getRuleContexts(Fluent_itemContext.class);
		}
		public Fluent_itemContext fluent_item(int i) {
			return getRuleContext(Fluent_itemContext.class,i);
		}
		public Fluent_declContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fluent_decl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterFluent_decl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitFluent_decl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitFluent_decl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Fluent_declContext fluent_decl() throws RecognitionException {
		Fluent_declContext _localctx = new Fluent_declContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_fluent_decl);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(520);
			match(FLUENT);
			setState(521);
			match(ID);
			setState(523);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LPAREN) {
				{
				setState(522);
				fluent_params();
				}
			}

			setState(525);
			match(LCURLY);
			setState(527);
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(526);
				fluent_item();
				}
				}
				setState(529);
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==ON || _la==INITIALLY );
			setState(531);
			match(RCURLY);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Fluent_paramsContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(JulayParser.LPAREN, 0); }
		public List<Fluent_paramContext> fluent_param() {
			return getRuleContexts(Fluent_paramContext.class);
		}
		public Fluent_paramContext fluent_param(int i) {
			return getRuleContext(Fluent_paramContext.class,i);
		}
		public TerminalNode RPAREN() { return getToken(JulayParser.RPAREN, 0); }
		public List<TerminalNode> COMMA() { return getTokens(JulayParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JulayParser.COMMA, i);
		}
		public Fluent_paramsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fluent_params; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterFluent_params(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitFluent_params(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitFluent_params(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Fluent_paramsContext fluent_params() throws RecognitionException {
		Fluent_paramsContext _localctx = new Fluent_paramsContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_fluent_params);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(533);
			match(LPAREN);
			setState(534);
			fluent_param();
			setState(539);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(535);
				match(COMMA);
				setState(536);
				fluent_param();
				}
				}
				setState(541);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(542);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Fluent_paramContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode COLON() { return getToken(JulayParser.COLON, 0); }
		public TypeExprContext typeExpr() {
			return getRuleContext(TypeExprContext.class,0);
		}
		public Fluent_paramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fluent_param; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterFluent_param(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitFluent_param(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitFluent_param(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Fluent_paramContext fluent_param() throws RecognitionException {
		Fluent_paramContext _localctx = new Fluent_paramContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_fluent_param);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(544);
			match(ID);
			setState(545);
			match(COLON);
			setState(546);
			typeExpr();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Fluent_itemContext extends ParserRuleContext {
		public TerminalNode INITIALLY() { return getToken(JulayParser.INITIALLY, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode ON() { return getToken(JulayParser.ON, 0); }
		public List<TerminalNode> ID() { return getTokens(JulayParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(JulayParser.ID, i);
		}
		public TerminalNode LPAREN() { return getToken(JulayParser.LPAREN, 0); }
		public On_arg_listContext on_arg_list() {
			return getRuleContext(On_arg_listContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(JulayParser.RPAREN, 0); }
		public TerminalNode ASGN_EQ() { return getToken(JulayParser.ASGN_EQ, 0); }
		public Fluent_targetContext fluent_target() {
			return getRuleContext(Fluent_targetContext.class,0);
		}
		public TerminalNode LBRACK() { return getToken(JulayParser.LBRACK, 0); }
		public TerminalNode RBRACK() { return getToken(JulayParser.RBRACK, 0); }
		public Fluent_itemContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fluent_item; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterFluent_item(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitFluent_item(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitFluent_item(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Fluent_itemContext fluent_item() throws RecognitionException {
		Fluent_itemContext _localctx = new Fluent_itemContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_fluent_item);
		int _la;
		try {
			setState(563);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INITIALLY:
				enterOuterAlt(_localctx, 1);
				{
				setState(548);
				match(INITIALLY);
				setState(549);
				expr(0);
				}
				break;
			case ON:
				enterOuterAlt(_localctx, 2);
				{
				setState(550);
				match(ON);
				setState(551);
				match(ID);
				setState(555);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==LBRACK) {
					{
					setState(552);
					match(LBRACK);
					setState(553);
					match(ID);
					setState(554);
					match(RBRACK);
					}
				}

				setState(557);
				match(LPAREN);
				setState(558);
				on_arg_list();
				setState(559);
				match(RPAREN);
				setState(560);
				match(ASGN_EQ);
				setState(561);
				fluent_target();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class On_arg_listContext extends ParserRuleContext {
		public List<On_argContext> on_arg() {
			return getRuleContexts(On_argContext.class);
		}
		public On_argContext on_arg(int i) {
			return getRuleContext(On_argContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JulayParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JulayParser.COMMA, i);
		}
		public On_arg_listContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_on_arg_list; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterOn_arg_list(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitOn_arg_list(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitOn_arg_list(this);
			else return visitor.visitChildren(this);
		}
	}

	public final On_arg_listContext on_arg_list() throws RecognitionException {
		On_arg_listContext _localctx = new On_arg_listContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_on_arg_list);
		int _la;
		try {
			setState(574);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case RPAREN:
				enterOuterAlt(_localctx, 1);
				{
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(566);
				on_arg();
				setState(571);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(567);
					match(COMMA);
					setState(568);
					on_arg();
					}
					}
					setState(573);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class On_argContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public On_argContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_on_arg; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterOn_arg(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitOn_arg(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitOn_arg(this);
			else return visitor.visitChildren(this);
		}
	}

	public final On_argContext on_arg() throws RecognitionException {
		On_argContext _localctx = new On_argContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_on_arg);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(576);
			match(ID);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Fluent_targetContext extends ParserRuleContext {
		public TerminalNode TRUE() { return getToken(JulayParser.TRUE, 0); }
		public TerminalNode FALSE() { return getToken(JulayParser.FALSE, 0); }
		public TerminalNode NOT() { return getToken(JulayParser.NOT, 0); }
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(JulayParser.LPAREN, 0); }
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode RPAREN() { return getToken(JulayParser.RPAREN, 0); }
		public List<TerminalNode> COMMA() { return getTokens(JulayParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JulayParser.COMMA, i);
		}
		public Fluent_targetContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fluent_target; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterFluent_target(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitFluent_target(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitFluent_target(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Fluent_targetContext fluent_target() throws RecognitionException {
		Fluent_targetContext _localctx = new Fluent_targetContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_fluent_target);
		int _la;
		try {
			setState(609);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TRUE:
				enterOuterAlt(_localctx, 1);
				{
				setState(578);
				match(TRUE);
				}
				break;
			case FALSE:
				enterOuterAlt(_localctx, 2);
				{
				setState(579);
				match(FALSE);
				}
				break;
			case NOT:
				enterOuterAlt(_localctx, 3);
				{
				setState(580);
				match(NOT);
				setState(581);
				match(ID);
				setState(593);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==LPAREN) {
					{
					setState(582);
					match(LPAREN);
					setState(583);
					expr(0);
					setState(588);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==COMMA) {
						{
						{
						setState(584);
						match(COMMA);
						setState(585);
						expr(0);
						}
						}
						setState(590);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(591);
					match(RPAREN);
					}
				}

				}
				break;
			case ID:
				enterOuterAlt(_localctx, 4);
				{
				setState(595);
				match(ID);
				setState(607);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==LPAREN) {
					{
					setState(596);
					match(LPAREN);
					setState(597);
					expr(0);
					setState(602);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==COMMA) {
						{
						{
						setState(598);
						match(COMMA);
						setState(599);
						expr(0);
						}
						}
						setState(604);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(605);
					match(RPAREN);
					}
				}

				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Proc_bodyContext extends ParserRuleContext {
		public VarContext var() {
			return getRuleContext(VarContext.class,0);
		}
		public ConstructorContext constructor() {
			return getRuleContext(ConstructorContext.class,0);
		}
		public TransitionContext transition() {
			return getRuleContext(TransitionContext.class,0);
		}
		public Return_actionContext return_action() {
			return getRuleContext(Return_actionContext.class,0);
		}
		public Proc_bodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_proc_body; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterProc_body(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitProc_body(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitProc_body(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Proc_bodyContext proc_body() throws RecognitionException {
		Proc_bodyContext _localctx = new Proc_bodyContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_proc_body);
		try {
			setState(615);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,63,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(611);
				var();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(612);
				constructor();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(613);
				transition();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(614);
				return_action();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FieldContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode COLON() { return getToken(JulayParser.COLON, 0); }
		public TypeExprContext typeExpr() {
			return getRuleContext(TypeExprContext.class,0);
		}
		public FieldContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_field; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterField(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitField(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitField(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FieldContext field() throws RecognitionException {
		FieldContext _localctx = new FieldContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_field);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(617);
			match(ID);
			setState(618);
			match(COLON);
			setState(619);
			typeExpr();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VarContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode COLON() { return getToken(JulayParser.COLON, 0); }
		public TypeExprContext typeExpr() {
			return getRuleContext(TypeExprContext.class,0);
		}
		public TerminalNode VAR() { return getToken(JulayParser.VAR, 0); }
		public TerminalNode CONST() { return getToken(JulayParser.CONST, 0); }
		public TerminalNode ASGN_EQ() { return getToken(JulayParser.ASGN_EQ, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public VarContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_var; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterVar(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitVar(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitVar(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VarContext var() throws RecognitionException {
		VarContext _localctx = new VarContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_var);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(621);
			_la = _input.LA(1);
			if ( !(_la==VAR || _la==CONST) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(622);
			match(ID);
			setState(623);
			match(COLON);
			setState(624);
			typeExpr();
			setState(627);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASGN_EQ) {
				{
				setState(625);
				match(ASGN_EQ);
				setState(626);
				expr(0);
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConstructorContext extends ParserRuleContext {
		public TerminalNode CONSTRUCTOR() { return getToken(JulayParser.CONSTRUCTOR, 0); }
		public List<ArgsContext> args() {
			return getRuleContexts(ArgsContext.class);
		}
		public ArgsContext args(int i) {
			return getRuleContext(ArgsContext.class,i);
		}
		public TerminalNode LCURLY() { return getToken(JulayParser.LCURLY, 0); }
		public TerminalNode RCURLY() { return getToken(JulayParser.RCURLY, 0); }
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode INITIALLY() { return getToken(JulayParser.INITIALLY, 0); }
		public TerminalNode ALSO() { return getToken(JulayParser.ALSO, 0); }
		public List<Constructor_bodyContext> constructor_body() {
			return getRuleContexts(Constructor_bodyContext.class);
		}
		public Constructor_bodyContext constructor_body(int i) {
			return getRuleContext(Constructor_bodyContext.class,i);
		}
		public ConstructorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constructor; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterConstructor(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitConstructor(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitConstructor(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConstructorContext constructor() throws RecognitionException {
		ConstructorContext _localctx = new ConstructorContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_constructor);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(629);
			match(CONSTRUCTOR);
			setState(630);
			_la = _input.LA(1);
			if ( !(_la==INITIALLY || _la==ID) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(631);
			args();
			setState(634);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ALSO) {
				{
				setState(632);
				match(ALSO);
				setState(633);
				args();
				}
			}

			setState(636);
			match(LCURLY);
			setState(640);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 35)) & ~0x3f) == 0 && ((1L << (_la - 35)) & 1006632961L) != 0)) {
				{
				{
				setState(637);
				constructor_body();
				}
				}
				setState(642);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(643);
			match(RCURLY);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TransitionContext extends ParserRuleContext {
		public TerminalNode TRANSITION() { return getToken(JulayParser.TRANSITION, 0); }
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public List<ArgsContext> args() {
			return getRuleContexts(ArgsContext.class);
		}
		public ArgsContext args(int i) {
			return getRuleContext(ArgsContext.class,i);
		}
		public TerminalNode LCURLY() { return getToken(JulayParser.LCURLY, 0); }
		public TerminalNode RCURLY() { return getToken(JulayParser.RCURLY, 0); }
		public TerminalNode ALSO() { return getToken(JulayParser.ALSO, 0); }
		public List<Action_bodyContext> action_body() {
			return getRuleContexts(Action_bodyContext.class);
		}
		public Action_bodyContext action_body(int i) {
			return getRuleContext(Action_bodyContext.class,i);
		}
		public TerminalNode INTERNAL() { return getToken(JulayParser.INTERNAL, 0); }
		public TerminalNode SERVICE() { return getToken(JulayParser.SERVICE, 0); }
		public TerminalNode CLIENT() { return getToken(JulayParser.CLIENT, 0); }
		public TransitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_transition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterTransition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitTransition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitTransition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TransitionContext transition() throws RecognitionException {
		TransitionContext _localctx = new TransitionContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_transition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(646);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1008806316530991104L) != 0)) {
				{
				setState(645);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 1008806316530991104L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
			}

			setState(648);
			match(TRANSITION);
			setState(649);
			match(ID);
			setState(650);
			args();
			setState(653);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ALSO) {
				{
				setState(651);
				match(ALSO);
				setState(652);
				args();
				}
			}

			setState(655);
			match(LCURLY);
			setState(659);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 35)) & ~0x3f) == 0 && ((1L << (_la - 35)) & 1040187393L) != 0)) {
				{
				{
				setState(656);
				action_body();
				}
				}
				setState(661);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(662);
			match(RCURLY);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Return_actionContext extends ParserRuleContext {
		public TerminalNode RETURN() { return getToken(JulayParser.RETURN, 0); }
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public ArgsContext args() {
			return getRuleContext(ArgsContext.class,0);
		}
		public TerminalNode LCURLY() { return getToken(JulayParser.LCURLY, 0); }
		public TerminalNode RCURLY() { return getToken(JulayParser.RCURLY, 0); }
		public List<Return_bodyContext> return_body() {
			return getRuleContexts(Return_bodyContext.class);
		}
		public Return_bodyContext return_body(int i) {
			return getRuleContext(Return_bodyContext.class,i);
		}
		public TerminalNode INTERNAL() { return getToken(JulayParser.INTERNAL, 0); }
		public TerminalNode SERVICE() { return getToken(JulayParser.SERVICE, 0); }
		public TerminalNode CLIENT() { return getToken(JulayParser.CLIENT, 0); }
		public Return_actionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_return_action; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterReturn_action(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitReturn_action(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitReturn_action(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Return_actionContext return_action() throws RecognitionException {
		Return_actionContext _localctx = new Return_actionContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_return_action);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(665);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 1008806316530991104L) != 0)) {
				{
				setState(664);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 1008806316530991104L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
			}

			setState(667);
			match(RETURN);
			setState(668);
			match(ID);
			setState(669);
			args();
			setState(670);
			match(LCURLY);
			setState(674);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==GUARD || _la==BEFORE) {
				{
				{
				setState(671);
				return_body();
				}
				}
				setState(676);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(677);
			match(RCURLY);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Return_bodyContext extends ParserRuleContext {
		public GuardContext guard() {
			return getRuleContext(GuardContext.class,0);
		}
		public BeforeContext before() {
			return getRuleContext(BeforeContext.class,0);
		}
		public Return_bodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_return_body; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterReturn_body(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitReturn_body(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitReturn_body(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Return_bodyContext return_body() throws RecognitionException {
		Return_bodyContext _localctx = new Return_bodyContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_return_body);
		try {
			setState(681);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case GUARD:
				enterOuterAlt(_localctx, 1);
				{
				setState(679);
				guard();
				}
				break;
			case BEFORE:
				enterOuterAlt(_localctx, 2);
				{
				setState(680);
				before();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgsContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(JulayParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(JulayParser.RPAREN, 0); }
		public List<ArgContext> arg() {
			return getRuleContexts(ArgContext.class);
		}
		public ArgContext arg(int i) {
			return getRuleContext(ArgContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JulayParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JulayParser.COMMA, i);
		}
		public ArgsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_args; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterArgs(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitArgs(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitArgs(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgsContext args() throws RecognitionException {
		ArgsContext _localctx = new ArgsContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_args);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(683);
			match(LPAREN);
			setState(685);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ID) {
				{
				setState(684);
				arg();
				}
			}

			setState(691);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(687);
				match(COMMA);
				setState(688);
				arg();
				}
				}
				setState(693);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(694);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode COLON() { return getToken(JulayParser.COLON, 0); }
		public TypeExprContext typeExpr() {
			return getRuleContext(TypeExprContext.class,0);
		}
		public ArgContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arg; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterArg(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitArg(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitArg(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgContext arg() throws RecognitionException {
		ArgContext _localctx = new ArgContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_arg);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(696);
			match(ID);
			setState(697);
			match(COLON);
			setState(698);
			typeExpr();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Constructor_bodyContext extends ParserRuleContext {
		public BeforeContext before() {
			return getRuleContext(BeforeContext.class,0);
		}
		public TransitContext transit() {
			return getRuleContext(TransitContext.class,0);
		}
		public ErrorContext error() {
			return getRuleContext(ErrorContext.class,0);
		}
		public AfterContext after() {
			return getRuleContext(AfterContext.class,0);
		}
		public Action_letContext action_let() {
			return getRuleContext(Action_letContext.class,0);
		}
		public Constructor_bodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constructor_body; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterConstructor_body(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitConstructor_body(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitConstructor_body(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Constructor_bodyContext constructor_body() throws RecognitionException {
		Constructor_bodyContext _localctx = new Constructor_bodyContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_constructor_body);
		try {
			setState(705);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case BEFORE:
				enterOuterAlt(_localctx, 1);
				{
				setState(700);
				before();
				}
				break;
			case TRANSIT:
				enterOuterAlt(_localctx, 2);
				{
				setState(701);
				transit();
				}
				break;
			case ERROR:
				enterOuterAlt(_localctx, 3);
				{
				setState(702);
				error();
				}
				break;
			case AFTER:
				enterOuterAlt(_localctx, 4);
				{
				setState(703);
				after();
				}
				break;
			case LET:
				enterOuterAlt(_localctx, 5);
				{
				setState(704);
				action_let();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Action_bodyContext extends ParserRuleContext {
		public GuardContext guard() {
			return getRuleContext(GuardContext.class,0);
		}
		public BeforeContext before() {
			return getRuleContext(BeforeContext.class,0);
		}
		public TransitContext transit() {
			return getRuleContext(TransitContext.class,0);
		}
		public ErrorContext error() {
			return getRuleContext(ErrorContext.class,0);
		}
		public AfterContext after() {
			return getRuleContext(AfterContext.class,0);
		}
		public Action_letContext action_let() {
			return getRuleContext(Action_letContext.class,0);
		}
		public Action_bodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_action_body; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterAction_body(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitAction_body(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitAction_body(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Action_bodyContext action_body() throws RecognitionException {
		Action_bodyContext _localctx = new Action_bodyContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_action_body);
		try {
			setState(713);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case GUARD:
				enterOuterAlt(_localctx, 1);
				{
				setState(707);
				guard();
				}
				break;
			case BEFORE:
				enterOuterAlt(_localctx, 2);
				{
				setState(708);
				before();
				}
				break;
			case TRANSIT:
				enterOuterAlt(_localctx, 3);
				{
				setState(709);
				transit();
				}
				break;
			case ERROR:
				enterOuterAlt(_localctx, 4);
				{
				setState(710);
				error();
				}
				break;
			case AFTER:
				enterOuterAlt(_localctx, 5);
				{
				setState(711);
				after();
				}
				break;
			case LET:
				enterOuterAlt(_localctx, 6);
				{
				setState(712);
				action_let();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Action_letContext extends ParserRuleContext {
		public TerminalNode LET() { return getToken(JulayParser.LET, 0); }
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode COLON() { return getToken(JulayParser.COLON, 0); }
		public TypeExprContext typeExpr() {
			return getRuleContext(TypeExprContext.class,0);
		}
		public TerminalNode ASGN_EQ() { return getToken(JulayParser.ASGN_EQ, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public Action_letContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_action_let; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterAction_let(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitAction_let(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitAction_let(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Action_letContext action_let() throws RecognitionException {
		Action_letContext _localctx = new Action_letContext(_ctx, getState());
		enterRule(_localctx, 98, RULE_action_let);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(715);
			match(LET);
			setState(716);
			match(ID);
			setState(717);
			match(COLON);
			setState(718);
			typeExpr();
			setState(719);
			match(ASGN_EQ);
			setState(720);
			expr(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class GuardContext extends ParserRuleContext {
		public TerminalNode GUARD() { return getToken(JulayParser.GUARD, 0); }
		public TerminalNode COLON() { return getToken(JulayParser.COLON, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public GuardContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_guard; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterGuard(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitGuard(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitGuard(this);
			else return visitor.visitChildren(this);
		}
	}

	public final GuardContext guard() throws RecognitionException {
		GuardContext _localctx = new GuardContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_guard);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(722);
			match(GUARD);
			setState(723);
			match(COLON);
			setState(724);
			expr(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TransitContext extends ParserRuleContext {
		public TerminalNode TRANSIT() { return getToken(JulayParser.TRANSIT, 0); }
		public TerminalNode COLON() { return getToken(JulayParser.COLON, 0); }
		public List<Transit_stmtContext> transit_stmt() {
			return getRuleContexts(Transit_stmtContext.class);
		}
		public Transit_stmtContext transit_stmt(int i) {
			return getRuleContext(Transit_stmtContext.class,i);
		}
		public TransitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_transit; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterTransit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitTransit(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitTransit(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TransitContext transit() throws RecognitionException {
		TransitContext _localctx = new TransitContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_transit);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(726);
			match(TRANSIT);
			setState(727);
			match(COLON);
			setState(731);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,77,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(728);
					transit_stmt();
					}
					} 
				}
				setState(733);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,77,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ErrorContext extends ParserRuleContext {
		public TerminalNode ERROR() { return getToken(JulayParser.ERROR, 0); }
		public TerminalNode COLON() { return getToken(JulayParser.COLON, 0); }
		public List<Error_armContext> error_arm() {
			return getRuleContexts(Error_armContext.class);
		}
		public Error_armContext error_arm(int i) {
			return getRuleContext(Error_armContext.class,i);
		}
		public ErrorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_error; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterError(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitError(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitError(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ErrorContext error() throws RecognitionException {
		ErrorContext _localctx = new ErrorContext(_ctx, getState());
		enterRule(_localctx, 104, RULE_error);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(734);
			match(ERROR);
			setState(735);
			match(COLON);
			setState(737);
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(736);
					error_arm();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(739);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,78,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Error_armContext extends ParserRuleContext {
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode ARROW() { return getToken(JulayParser.ARROW, 0); }
		public Error_armContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_error_arm; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterError_arm(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitError_arm(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitError_arm(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Error_armContext error_arm() throws RecognitionException {
		Error_armContext _localctx = new Error_armContext(_ctx, getState());
		enterRule(_localctx, 106, RULE_error_arm);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(741);
			expr(0);
			setState(742);
			match(ARROW);
			setState(743);
			expr(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Transit_stmtContext extends ParserRuleContext {
		public Var_transitContext var_transit() {
			return getRuleContext(Var_transitContext.class,0);
		}
		public TerminalNode IF() { return getToken(JulayParser.IF, 0); }
		public TerminalNode LPAREN() { return getToken(JulayParser.LPAREN, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(JulayParser.RPAREN, 0); }
		public List<TerminalNode> LCURLY() { return getTokens(JulayParser.LCURLY); }
		public TerminalNode LCURLY(int i) {
			return getToken(JulayParser.LCURLY, i);
		}
		public List<TerminalNode> RCURLY() { return getTokens(JulayParser.RCURLY); }
		public TerminalNode RCURLY(int i) {
			return getToken(JulayParser.RCURLY, i);
		}
		public List<Transit_stmtContext> transit_stmt() {
			return getRuleContexts(Transit_stmtContext.class);
		}
		public Transit_stmtContext transit_stmt(int i) {
			return getRuleContext(Transit_stmtContext.class,i);
		}
		public TerminalNode ELSE() { return getToken(JulayParser.ELSE, 0); }
		public Transit_stmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_transit_stmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterTransit_stmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitTransit_stmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitTransit_stmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Transit_stmtContext transit_stmt() throws RecognitionException {
		Transit_stmtContext _localctx = new Transit_stmtContext(_ctx, getState());
		enterRule(_localctx, 108, RULE_transit_stmt);
		int _la;
		try {
			setState(769);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LET:
			case THIS:
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(745);
				var_transit();
				}
				break;
			case IF:
				enterOuterAlt(_localctx, 2);
				{
				setState(746);
				match(IF);
				setState(747);
				match(LPAREN);
				setState(748);
				expr(0);
				setState(749);
				match(RPAREN);
				setState(750);
				match(LCURLY);
				setState(754);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (((((_la - 33)) & ~0x3f) == 0 && ((1L << (_la - 33)) & 2267742732293L) != 0)) {
					{
					{
					setState(751);
					transit_stmt();
					}
					}
					setState(756);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(757);
				match(RCURLY);
				setState(767);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ELSE) {
					{
					setState(758);
					match(ELSE);
					setState(759);
					match(LCURLY);
					setState(763);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (((((_la - 33)) & ~0x3f) == 0 && ((1L << (_la - 33)) & 2267742732293L) != 0)) {
						{
						{
						setState(760);
						transit_stmt();
						}
						}
						setState(765);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					setState(766);
					match(RCURLY);
					}
				}

				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Var_transitContext extends ParserRuleContext {
		public Field_accessContext field_access() {
			return getRuleContext(Field_accessContext.class,0);
		}
		public TerminalNode ASGN_EQ() { return getToken(JulayParser.ASGN_EQ, 0); }
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode THIS() { return getToken(JulayParser.THIS, 0); }
		public TerminalNode DOT() { return getToken(JulayParser.DOT, 0); }
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode LBRACK() { return getToken(JulayParser.LBRACK, 0); }
		public TerminalNode RBRACK() { return getToken(JulayParser.RBRACK, 0); }
		public TerminalNode LET() { return getToken(JulayParser.LET, 0); }
		public TerminalNode COLON() { return getToken(JulayParser.COLON, 0); }
		public TypeExprContext typeExpr() {
			return getRuleContext(TypeExprContext.class,0);
		}
		public Var_transitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_var_transit; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterVar_transit(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitVar_transit(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitVar_transit(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Var_transitContext var_transit() throws RecognitionException {
		Var_transitContext _localctx = new Var_transitContext(_ctx, getState());
		enterRule(_localctx, 110, RULE_var_transit);
		try {
			setState(798);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,83,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(771);
				field_access();
				setState(772);
				match(ASGN_EQ);
				setState(773);
				expr(0);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(775);
				match(THIS);
				setState(776);
				match(DOT);
				setState(777);
				match(ID);
				setState(778);
				match(LBRACK);
				setState(779);
				expr(0);
				setState(780);
				match(RBRACK);
				setState(781);
				match(ASGN_EQ);
				setState(782);
				expr(0);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(784);
				match(ID);
				setState(785);
				match(LBRACK);
				setState(786);
				expr(0);
				setState(787);
				match(RBRACK);
				setState(788);
				match(ASGN_EQ);
				setState(789);
				expr(0);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(791);
				match(LET);
				setState(792);
				match(ID);
				setState(793);
				match(COLON);
				setState(794);
				typeExpr();
				setState(795);
				match(ASGN_EQ);
				setState(796);
				expr(0);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BeforeContext extends ParserRuleContext {
		public TerminalNode BEFORE() { return getToken(JulayParser.BEFORE, 0); }
		public TerminalNode COLON() { return getToken(JulayParser.COLON, 0); }
		public List<Call_stmtContext> call_stmt() {
			return getRuleContexts(Call_stmtContext.class);
		}
		public Call_stmtContext call_stmt(int i) {
			return getRuleContext(Call_stmtContext.class,i);
		}
		public BeforeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_before; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterBefore(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitBefore(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitBefore(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BeforeContext before() throws RecognitionException {
		BeforeContext _localctx = new BeforeContext(_ctx, getState());
		enterRule(_localctx, 112, RULE_before);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(800);
			match(BEFORE);
			setState(801);
			match(COLON);
			setState(803);
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(802);
				call_stmt();
				}
				}
				setState(805);
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==ID );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AfterContext extends ParserRuleContext {
		public TerminalNode AFTER() { return getToken(JulayParser.AFTER, 0); }
		public TerminalNode COLON() { return getToken(JulayParser.COLON, 0); }
		public List<Call_stmtContext> call_stmt() {
			return getRuleContexts(Call_stmtContext.class);
		}
		public Call_stmtContext call_stmt(int i) {
			return getRuleContext(Call_stmtContext.class,i);
		}
		public AfterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_after; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterAfter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitAfter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitAfter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AfterContext after() throws RecognitionException {
		AfterContext _localctx = new AfterContext(_ctx, getState());
		enterRule(_localctx, 114, RULE_after);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(807);
			match(AFTER);
			setState(808);
			match(COLON);
			setState(810);
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(809);
				call_stmt();
				}
				}
				setState(812);
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==ID );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Call_stmtContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(JulayParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(JulayParser.RPAREN, 0); }
		public TypeArgsContext typeArgs() {
			return getRuleContext(TypeArgsContext.class,0);
		}
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JulayParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JulayParser.COMMA, i);
		}
		public Call_stmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_call_stmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterCall_stmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitCall_stmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitCall_stmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Call_stmtContext call_stmt() throws RecognitionException {
		Call_stmtContext _localctx = new Call_stmtContext(_ctx, getState());
		enterRule(_localctx, 116, RULE_call_stmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(814);
			match(ID);
			setState(816);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LT) {
				{
				setState(815);
				typeArgs();
				}
			}

			setState(818);
			match(LPAREN);
			setState(827);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 6755511110383632L) != 0) || ((((_la - 69)) & ~0x3f) == 0 && ((1L << (_la - 69)) & 121L) != 0)) {
				{
				setState(819);
				expr(0);
				setState(824);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(820);
					match(COMMA);
					setState(821);
					expr(0);
					}
					}
					setState(826);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(829);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExprContext extends ParserRuleContext {
		public LiteralContext literal() {
			return getRuleContext(LiteralContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(JulayParser.LPAREN, 0); }
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode RPAREN() { return getToken(JulayParser.RPAREN, 0); }
		public Method_prop_exprContext method_prop_expr() {
			return getRuleContext(Method_prop_exprContext.class,0);
		}
		public Index_exprContext index_expr() {
			return getRuleContext(Index_exprContext.class,0);
		}
		public Fun_callContext fun_call() {
			return getRuleContext(Fun_callContext.class,0);
		}
		public Field_accessContext field_access() {
			return getRuleContext(Field_accessContext.class,0);
		}
		public Record_literalContext record_literal() {
			return getRuleContext(Record_literalContext.class,0);
		}
		public Handler_refContext handler_ref() {
			return getRuleContext(Handler_refContext.class,0);
		}
		public TerminalNode NOT() { return getToken(JulayParser.NOT, 0); }
		public TerminalNode AND() { return getToken(JulayParser.AND, 0); }
		public TerminalNode OR() { return getToken(JulayParser.OR, 0); }
		public TerminalNode IF() { return getToken(JulayParser.IF, 0); }
		public TerminalNode ELSE() { return getToken(JulayParser.ELSE, 0); }
		public List<TerminalNode> LCURLY() { return getTokens(JulayParser.LCURLY); }
		public TerminalNode LCURLY(int i) {
			return getToken(JulayParser.LCURLY, i);
		}
		public List<TerminalNode> RCURLY() { return getTokens(JulayParser.RCURLY); }
		public TerminalNode RCURLY(int i) {
			return getToken(JulayParser.RCURLY, i);
		}
		public TerminalNode LET() { return getToken(JulayParser.LET, 0); }
		public List<TerminalNode> ID() { return getTokens(JulayParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(JulayParser.ID, i);
		}
		public TerminalNode COLON() { return getToken(JulayParser.COLON, 0); }
		public TypeExprContext typeExpr() {
			return getRuleContext(TypeExprContext.class,0);
		}
		public TerminalNode ASGN_EQ() { return getToken(JulayParser.ASGN_EQ, 0); }
		public TerminalNode WHEN() { return getToken(JulayParser.WHEN, 0); }
		public List<When_subject_armContext> when_subject_arm() {
			return getRuleContexts(When_subject_armContext.class);
		}
		public When_subject_armContext when_subject_arm(int i) {
			return getRuleContext(When_subject_armContext.class,i);
		}
		public List<When_guard_armContext> when_guard_arm() {
			return getRuleContexts(When_guard_armContext.class);
		}
		public When_guard_armContext when_guard_arm(int i) {
			return getRuleContext(When_guard_armContext.class,i);
		}
		public TerminalNode FORALL() { return getToken(JulayParser.FORALL, 0); }
		public List<TerminalNode> COMMA() { return getTokens(JulayParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JulayParser.COMMA, i);
		}
		public TerminalNode EXISTS() { return getToken(JulayParser.EXISTS, 0); }
		public TerminalNode TIMES() { return getToken(JulayParser.TIMES, 0); }
		public TerminalNode DIV() { return getToken(JulayParser.DIV, 0); }
		public TerminalNode MOD() { return getToken(JulayParser.MOD, 0); }
		public TerminalNode PLUS() { return getToken(JulayParser.PLUS, 0); }
		public TerminalNode MINUS() { return getToken(JulayParser.MINUS, 0); }
		public TerminalNode LT() { return getToken(JulayParser.LT, 0); }
		public TerminalNode LTE() { return getToken(JulayParser.LTE, 0); }
		public TerminalNode GT() { return getToken(JulayParser.GT, 0); }
		public TerminalNode GTE() { return getToken(JulayParser.GTE, 0); }
		public TerminalNode IN() { return getToken(JulayParser.IN, 0); }
		public TerminalNode NIN() { return getToken(JulayParser.NIN, 0); }
		public TerminalNode EQ() { return getToken(JulayParser.EQ, 0); }
		public TerminalNode NEQ() { return getToken(JulayParser.NEQ, 0); }
		public TerminalNode IMPLIES() { return getToken(JulayParser.IMPLIES, 0); }
		public TerminalNode IFF() { return getToken(JulayParser.IFF, 0); }
		public TerminalNode TO() { return getToken(JulayParser.TO, 0); }
		public ExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprContext expr() throws RecognitionException {
		return expr(0);
	}

	private ExprContext expr(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExprContext _localctx = new ExprContext(_ctx, _parentState);
		ExprContext _prevctx = _localctx;
		int _startState = 118;
		enterRecursionRule(_localctx, 118, RULE_expr, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(932);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,96,_ctx) ) {
			case 1:
				{
				setState(832);
				literal();
				}
				break;
			case 2:
				{
				setState(833);
				match(LPAREN);
				setState(834);
				expr(0);
				setState(835);
				match(RPAREN);
				}
				break;
			case 3:
				{
				setState(837);
				method_prop_expr();
				}
				break;
			case 4:
				{
				setState(838);
				index_expr(0);
				}
				break;
			case 5:
				{
				setState(839);
				fun_call();
				}
				break;
			case 6:
				{
				setState(840);
				field_access();
				}
				break;
			case 7:
				{
				setState(841);
				record_literal();
				}
				break;
			case 8:
				{
				setState(842);
				handler_ref();
				}
				break;
			case 9:
				{
				setState(843);
				match(NOT);
				setState(844);
				expr(27);
				}
				break;
			case 10:
				{
				setState(845);
				match(AND);
				setState(846);
				expr(26);
				}
				break;
			case 11:
				{
				setState(847);
				match(OR);
				setState(848);
				expr(25);
				}
				break;
			case 12:
				{
				setState(849);
				match(IF);
				setState(850);
				match(LPAREN);
				setState(851);
				expr(0);
				setState(852);
				match(RPAREN);
				setState(858);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case LCURLY:
					{
					setState(853);
					match(LCURLY);
					setState(854);
					expr(0);
					setState(855);
					match(RCURLY);
					}
					break;
				case LPAREN:
				case TRUE:
				case FALSE:
				case AND:
				case OR:
				case NOT:
				case IF:
				case LET:
				case WHEN:
				case FORALL:
				case EXISTS:
				case THIS:
				case REAL:
				case INT:
				case ID:
				case STRING:
					{
					setState(857);
					expr(0);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(860);
				match(ELSE);
				setState(866);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case LCURLY:
					{
					setState(861);
					match(LCURLY);
					setState(862);
					expr(0);
					setState(863);
					match(RCURLY);
					}
					break;
				case LPAREN:
				case TRUE:
				case FALSE:
				case AND:
				case OR:
				case NOT:
				case IF:
				case LET:
				case WHEN:
				case FORALL:
				case EXISTS:
				case THIS:
				case REAL:
				case INT:
				case ID:
				case STRING:
					{
					setState(865);
					expr(0);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				break;
			case 13:
				{
				setState(868);
				match(LET);
				setState(869);
				match(LPAREN);
				setState(870);
				match(ID);
				setState(871);
				match(COLON);
				setState(872);
				typeExpr();
				setState(873);
				match(ASGN_EQ);
				setState(874);
				expr(0);
				setState(875);
				match(RPAREN);
				setState(881);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case LCURLY:
					{
					setState(876);
					match(LCURLY);
					setState(877);
					expr(0);
					setState(878);
					match(RCURLY);
					}
					break;
				case LPAREN:
				case TRUE:
				case FALSE:
				case AND:
				case OR:
				case NOT:
				case IF:
				case LET:
				case WHEN:
				case FORALL:
				case EXISTS:
				case THIS:
				case REAL:
				case INT:
				case ID:
				case STRING:
					{
					setState(880);
					expr(0);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				break;
			case 14:
				{
				setState(883);
				match(WHEN);
				setState(884);
				match(LPAREN);
				setState(885);
				expr(0);
				setState(886);
				match(RPAREN);
				setState(887);
				match(LCURLY);
				setState(889);
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(888);
					when_subject_arm();
					}
					}
					setState(891);
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 17179875344L) != 0) || ((((_la - 72)) & ~0x3f) == 0 && ((1L << (_la - 72)) & 15L) != 0) );
				setState(893);
				match(RCURLY);
				}
				break;
			case 15:
				{
				setState(895);
				match(WHEN);
				setState(896);
				match(LCURLY);
				setState(898);
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(897);
					when_guard_arm();
					}
					}
					setState(900);
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 6755528290252816L) != 0) || ((((_la - 69)) & ~0x3f) == 0 && ((1L << (_la - 69)) & 121L) != 0) );
				setState(902);
				match(RCURLY);
				}
				break;
			case 16:
				{
				setState(904);
				match(FORALL);
				setState(905);
				match(ID);
				setState(910);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(906);
					match(COMMA);
					setState(907);
					match(ID);
					}
					}
					setState(912);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(913);
				match(COLON);
				setState(914);
				typeExpr();
				setState(915);
				match(COMMA);
				setState(916);
				expr(2);
				}
				break;
			case 17:
				{
				setState(918);
				match(EXISTS);
				setState(919);
				match(ID);
				setState(924);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(920);
					match(COMMA);
					setState(921);
					match(ID);
					}
					}
					setState(926);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(927);
				match(COLON);
				setState(928);
				typeExpr();
				setState(929);
				match(COMMA);
				setState(930);
				expr(1);
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(990);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,98,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(988);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,97,_ctx) ) {
					case 1:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(934);
						if (!(precpred(_ctx, 24))) throw new FailedPredicateException(this, "precpred(_ctx, 24)");
						setState(935);
						match(TIMES);
						setState(936);
						expr(25);
						}
						break;
					case 2:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(937);
						if (!(precpred(_ctx, 23))) throw new FailedPredicateException(this, "precpred(_ctx, 23)");
						setState(938);
						match(DIV);
						setState(939);
						expr(24);
						}
						break;
					case 3:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(940);
						if (!(precpred(_ctx, 22))) throw new FailedPredicateException(this, "precpred(_ctx, 22)");
						setState(941);
						match(MOD);
						setState(942);
						expr(23);
						}
						break;
					case 4:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(943);
						if (!(precpred(_ctx, 21))) throw new FailedPredicateException(this, "precpred(_ctx, 21)");
						setState(944);
						match(PLUS);
						setState(945);
						expr(22);
						}
						break;
					case 5:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(946);
						if (!(precpred(_ctx, 20))) throw new FailedPredicateException(this, "precpred(_ctx, 20)");
						setState(947);
						match(MINUS);
						setState(948);
						expr(21);
						}
						break;
					case 6:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(949);
						if (!(precpred(_ctx, 19))) throw new FailedPredicateException(this, "precpred(_ctx, 19)");
						setState(950);
						match(LT);
						setState(951);
						expr(20);
						}
						break;
					case 7:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(952);
						if (!(precpred(_ctx, 18))) throw new FailedPredicateException(this, "precpred(_ctx, 18)");
						setState(953);
						match(LTE);
						setState(954);
						expr(19);
						}
						break;
					case 8:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(955);
						if (!(precpred(_ctx, 17))) throw new FailedPredicateException(this, "precpred(_ctx, 17)");
						setState(956);
						match(GT);
						setState(957);
						expr(18);
						}
						break;
					case 9:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(958);
						if (!(precpred(_ctx, 16))) throw new FailedPredicateException(this, "precpred(_ctx, 16)");
						setState(959);
						match(GTE);
						setState(960);
						expr(17);
						}
						break;
					case 10:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(961);
						if (!(precpred(_ctx, 15))) throw new FailedPredicateException(this, "precpred(_ctx, 15)");
						setState(962);
						match(IN);
						setState(963);
						expr(16);
						}
						break;
					case 11:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(964);
						if (!(precpred(_ctx, 14))) throw new FailedPredicateException(this, "precpred(_ctx, 14)");
						setState(965);
						match(NIN);
						setState(966);
						expr(15);
						}
						break;
					case 12:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(967);
						if (!(precpred(_ctx, 13))) throw new FailedPredicateException(this, "precpred(_ctx, 13)");
						setState(968);
						match(EQ);
						setState(969);
						expr(14);
						}
						break;
					case 13:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(970);
						if (!(precpred(_ctx, 12))) throw new FailedPredicateException(this, "precpred(_ctx, 12)");
						setState(971);
						match(NEQ);
						setState(972);
						expr(13);
						}
						break;
					case 14:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(973);
						if (!(precpred(_ctx, 11))) throw new FailedPredicateException(this, "precpred(_ctx, 11)");
						setState(974);
						match(AND);
						setState(975);
						expr(12);
						}
						break;
					case 15:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(976);
						if (!(precpred(_ctx, 10))) throw new FailedPredicateException(this, "precpred(_ctx, 10)");
						setState(977);
						match(OR);
						setState(978);
						expr(11);
						}
						break;
					case 16:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(979);
						if (!(precpred(_ctx, 9))) throw new FailedPredicateException(this, "precpred(_ctx, 9)");
						setState(980);
						match(IMPLIES);
						setState(981);
						expr(9);
						}
						break;
					case 17:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(982);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(983);
						match(IFF);
						setState(984);
						expr(9);
						}
						break;
					case 18:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(985);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(986);
						match(TO);
						setState(987);
						expr(8);
						}
						break;
					}
					}
				}
				setState(992);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,98,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class When_subject_armContext extends ParserRuleContext {
		public When_patternContext when_pattern() {
			return getRuleContext(When_patternContext.class,0);
		}
		public TerminalNode ARROW() { return getToken(JulayParser.ARROW, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode ELSE() { return getToken(JulayParser.ELSE, 0); }
		public When_subject_armContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_when_subject_arm; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterWhen_subject_arm(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitWhen_subject_arm(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitWhen_subject_arm(this);
			else return visitor.visitChildren(this);
		}
	}

	public final When_subject_armContext when_subject_arm() throws RecognitionException {
		When_subject_armContext _localctx = new When_subject_armContext(_ctx, getState());
		enterRule(_localctx, 120, RULE_when_subject_arm);
		try {
			setState(1000);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LPAREN:
			case TRUE:
			case FALSE:
			case REAL:
			case INT:
			case ID:
			case STRING:
				enterOuterAlt(_localctx, 1);
				{
				setState(993);
				when_pattern();
				setState(994);
				match(ARROW);
				setState(995);
				expr(0);
				}
				break;
			case ELSE:
				enterOuterAlt(_localctx, 2);
				{
				setState(997);
				match(ELSE);
				setState(998);
				match(ARROW);
				setState(999);
				expr(0);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class When_guard_armContext extends ParserRuleContext {
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode ARROW() { return getToken(JulayParser.ARROW, 0); }
		public TerminalNode ELSE() { return getToken(JulayParser.ELSE, 0); }
		public When_guard_armContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_when_guard_arm; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterWhen_guard_arm(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitWhen_guard_arm(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitWhen_guard_arm(this);
			else return visitor.visitChildren(this);
		}
	}

	public final When_guard_armContext when_guard_arm() throws RecognitionException {
		When_guard_armContext _localctx = new When_guard_armContext(_ctx, getState());
		enterRule(_localctx, 122, RULE_when_guard_arm);
		try {
			setState(1009);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case LPAREN:
			case TRUE:
			case FALSE:
			case AND:
			case OR:
			case NOT:
			case IF:
			case LET:
			case WHEN:
			case FORALL:
			case EXISTS:
			case THIS:
			case REAL:
			case INT:
			case ID:
			case STRING:
				enterOuterAlt(_localctx, 1);
				{
				setState(1002);
				expr(0);
				setState(1003);
				match(ARROW);
				setState(1004);
				expr(0);
				}
				break;
			case ELSE:
				enterOuterAlt(_localctx, 2);
				{
				setState(1006);
				match(ELSE);
				setState(1007);
				match(ARROW);
				setState(1008);
				expr(0);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class When_patternContext extends ParserRuleContext {
		public LiteralContext literal() {
			return getRuleContext(LiteralContext.class,0);
		}
		public Record_literalContext record_literal() {
			return getRuleContext(Record_literalContext.class,0);
		}
		public When_patternContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_when_pattern; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterWhen_pattern(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitWhen_pattern(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitWhen_pattern(this);
			else return visitor.visitChildren(this);
		}
	}

	public final When_patternContext when_pattern() throws RecognitionException {
		When_patternContext _localctx = new When_patternContext(_ctx, getState());
		enterRule(_localctx, 124, RULE_when_pattern);
		try {
			setState(1013);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TRUE:
			case FALSE:
			case REAL:
			case INT:
			case STRING:
				enterOuterAlt(_localctx, 1);
				{
				setState(1011);
				literal();
				}
				break;
			case LPAREN:
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(1012);
				record_literal();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Proc_exprContext extends ParserRuleContext {
		public Qualified_nameContext qualified_name() {
			return getRuleContext(Qualified_nameContext.class,0);
		}
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(JulayParser.LPAREN, 0); }
		public List<Proc_exprContext> proc_expr() {
			return getRuleContexts(Proc_exprContext.class);
		}
		public Proc_exprContext proc_expr(int i) {
			return getRuleContext(Proc_exprContext.class,i);
		}
		public TerminalNode RPAREN() { return getToken(JulayParser.RPAREN, 0); }
		public TerminalNode PARALLEL() { return getToken(JulayParser.PARALLEL, 0); }
		public Proc_exprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_proc_expr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterProc_expr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitProc_expr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitProc_expr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Proc_exprContext proc_expr() throws RecognitionException {
		return proc_expr(0);
	}

	private Proc_exprContext proc_expr(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		Proc_exprContext _localctx = new Proc_exprContext(_ctx, _parentState);
		Proc_exprContext _prevctx = _localctx;
		int _startState = 126;
		enterRecursionRule(_localctx, 126, RULE_proc_expr, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(1022);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,102,_ctx) ) {
			case 1:
				{
				setState(1016);
				qualified_name();
				}
				break;
			case 2:
				{
				setState(1017);
				match(ID);
				}
				break;
			case 3:
				{
				setState(1018);
				match(LPAREN);
				setState(1019);
				proc_expr(0);
				setState(1020);
				match(RPAREN);
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(1029);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,103,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new Proc_exprContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_proc_expr);
					setState(1024);
					if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
					setState(1025);
					match(PARALLEL);
					setState(1026);
					proc_expr(2);
					}
					}
				}
				setState(1031);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,103,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Handler_refContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(JulayParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(JulayParser.ID, i);
		}
		public List<TerminalNode> DOT() { return getTokens(JulayParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(JulayParser.DOT, i);
		}
		public TerminalNode PROCFUN_ARROW() { return getToken(JulayParser.PROCFUN_ARROW, 0); }
		public Handler_refContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_handler_ref; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterHandler_ref(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitHandler_ref(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitHandler_ref(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Handler_refContext handler_ref() throws RecognitionException {
		Handler_refContext _localctx = new Handler_refContext(_ctx, getState());
		enterRule(_localctx, 128, RULE_handler_ref);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1032);
			match(ID);
			setState(1033);
			match(DOT);
			setState(1034);
			match(ID);
			setState(1035);
			match(PROCFUN_ARROW);
			setState(1036);
			match(ID);
			setState(1037);
			match(DOT);
			setState(1038);
			match(ID);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LiteralContext extends ParserRuleContext {
		public TerminalNode INT() { return getToken(JulayParser.INT, 0); }
		public TerminalNode REAL() { return getToken(JulayParser.REAL, 0); }
		public TerminalNode TRUE() { return getToken(JulayParser.TRUE, 0); }
		public TerminalNode FALSE() { return getToken(JulayParser.FALSE, 0); }
		public TerminalNode STRING() { return getToken(JulayParser.STRING, 0); }
		public LiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_literal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LiteralContext literal() throws RecognitionException {
		LiteralContext _localctx = new LiteralContext(_ctx, getState());
		enterRule(_localctx, 130, RULE_literal);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1040);
			_la = _input.LA(1);
			if ( !(_la==TRUE || _la==FALSE || ((((_la - 72)) & ~0x3f) == 0 && ((1L << (_la - 72)) & 11L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Index_exprContext extends ParserRuleContext {
		public TerminalNode LBRACK() { return getToken(JulayParser.LBRACK, 0); }
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode RBRACK() { return getToken(JulayParser.RBRACK, 0); }
		public Fun_callContext fun_call() {
			return getRuleContext(Fun_callContext.class,0);
		}
		public Field_accessContext field_access() {
			return getRuleContext(Field_accessContext.class,0);
		}
		public List<TerminalNode> LPAREN() { return getTokens(JulayParser.LPAREN); }
		public TerminalNode LPAREN(int i) {
			return getToken(JulayParser.LPAREN, i);
		}
		public List<TerminalNode> RPAREN() { return getTokens(JulayParser.RPAREN); }
		public TerminalNode RPAREN(int i) {
			return getToken(JulayParser.RPAREN, i);
		}
		public TerminalNode DOT() { return getToken(JulayParser.DOT, 0); }
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public List<Call_argContext> call_arg() {
			return getRuleContexts(Call_argContext.class);
		}
		public Call_argContext call_arg(int i) {
			return getRuleContext(Call_argContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JulayParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JulayParser.COMMA, i);
		}
		public Index_exprContext index_expr() {
			return getRuleContext(Index_exprContext.class,0);
		}
		public Index_exprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_index_expr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterIndex_expr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitIndex_expr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitIndex_expr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Index_exprContext index_expr() throws RecognitionException {
		return index_expr(0);
	}

	private Index_exprContext index_expr(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		Index_exprContext _localctx = new Index_exprContext(_ctx, _parentState);
		Index_exprContext _prevctx = _localctx;
		int _startState = 132;
		enterRecursionRule(_localctx, 132, RULE_index_expr, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(1088);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,109,_ctx) ) {
			case 1:
				{
				setState(1049);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,104,_ctx) ) {
				case 1:
					{
					setState(1043);
					fun_call();
					}
					break;
				case 2:
					{
					setState(1044);
					field_access();
					}
					break;
				case 3:
					{
					setState(1045);
					match(LPAREN);
					setState(1046);
					expr(0);
					setState(1047);
					match(RPAREN);
					}
					break;
				}
				setState(1051);
				match(LBRACK);
				setState(1052);
				expr(0);
				setState(1053);
				match(RBRACK);
				}
				break;
			case 2:
				{
				setState(1061);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,105,_ctx) ) {
				case 1:
					{
					setState(1055);
					fun_call();
					}
					break;
				case 2:
					{
					setState(1056);
					field_access();
					}
					break;
				case 3:
					{
					setState(1057);
					match(LPAREN);
					setState(1058);
					expr(0);
					setState(1059);
					match(RPAREN);
					}
					break;
				}
				setState(1063);
				match(DOT);
				setState(1064);
				match(ID);
				setState(1065);
				match(LPAREN);
				setState(1074);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 6755511110383632L) != 0) || ((((_la - 69)) & ~0x3f) == 0 && ((1L << (_la - 69)) & 121L) != 0)) {
					{
					setState(1066);
					call_arg();
					setState(1071);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==COMMA) {
						{
						{
						setState(1067);
						match(COMMA);
						setState(1068);
						call_arg();
						}
						}
						setState(1073);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(1076);
				match(RPAREN);
				}
				break;
			case 3:
				{
				setState(1083);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case ID:
					{
					setState(1078);
					fun_call();
					}
					break;
				case LPAREN:
					{
					setState(1079);
					match(LPAREN);
					setState(1080);
					expr(0);
					setState(1081);
					match(RPAREN);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(1085);
				match(DOT);
				setState(1086);
				match(ID);
				}
				break;
			}
			_ctx.stop = _input.LT(-1);
			setState(1115);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,113,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(1113);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,112,_ctx) ) {
					case 1:
						{
						_localctx = new Index_exprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_index_expr);
						setState(1090);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(1091);
						match(LBRACK);
						setState(1092);
						expr(0);
						setState(1093);
						match(RBRACK);
						}
						break;
					case 2:
						{
						_localctx = new Index_exprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_index_expr);
						setState(1095);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(1096);
						match(DOT);
						setState(1097);
						match(ID);
						setState(1098);
						match(LPAREN);
						setState(1107);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 6755511110383632L) != 0) || ((((_la - 69)) & ~0x3f) == 0 && ((1L << (_la - 69)) & 121L) != 0)) {
							{
							setState(1099);
							call_arg();
							setState(1104);
							_errHandler.sync(this);
							_la = _input.LA(1);
							while (_la==COMMA) {
								{
								{
								setState(1100);
								match(COMMA);
								setState(1101);
								call_arg();
								}
								}
								setState(1106);
								_errHandler.sync(this);
								_la = _input.LA(1);
							}
							}
						}

						setState(1109);
						match(RPAREN);
						}
						break;
					case 3:
						{
						_localctx = new Index_exprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_index_expr);
						setState(1110);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(1111);
						match(DOT);
						setState(1112);
						match(ID);
						}
						break;
					}
					} 
				}
				setState(1117);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,113,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Method_prop_exprContext extends ParserRuleContext {
		public Method_callContext method_call() {
			return getRuleContext(Method_callContext.class,0);
		}
		public List<TerminalNode> DOT() { return getTokens(JulayParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(JulayParser.DOT, i);
		}
		public List<TerminalNode> ID() { return getTokens(JulayParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(JulayParser.ID, i);
		}
		public Method_prop_exprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_method_prop_expr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterMethod_prop_expr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitMethod_prop_expr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitMethod_prop_expr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Method_prop_exprContext method_prop_expr() throws RecognitionException {
		Method_prop_exprContext _localctx = new Method_prop_exprContext(_ctx, getState());
		enterRule(_localctx, 134, RULE_method_prop_expr);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(1118);
			method_call();
			setState(1123);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,114,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(1119);
					match(DOT);
					setState(1120);
					match(ID);
					}
					} 
				}
				setState(1125);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,114,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Method_callContext extends ParserRuleContext {
		public TerminalNode THIS() { return getToken(JulayParser.THIS, 0); }
		public TerminalNode LPAREN() { return getToken(JulayParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(JulayParser.RPAREN, 0); }
		public List<TerminalNode> DOT() { return getTokens(JulayParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(JulayParser.DOT, i);
		}
		public List<TerminalNode> ID() { return getTokens(JulayParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(JulayParser.ID, i);
		}
		public List<Call_argContext> call_arg() {
			return getRuleContexts(Call_argContext.class);
		}
		public Call_argContext call_arg(int i) {
			return getRuleContext(Call_argContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JulayParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JulayParser.COMMA, i);
		}
		public Method_callContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_method_call; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterMethod_call(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitMethod_call(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitMethod_call(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Method_callContext method_call() throws RecognitionException {
		Method_callContext _localctx = new Method_callContext(_ctx, getState());
		enterRule(_localctx, 136, RULE_method_call);
		int _la;
		try {
			setState(1164);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case THIS:
				enterOuterAlt(_localctx, 1);
				{
				setState(1126);
				match(THIS);
				setState(1129);
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(1127);
					match(DOT);
					setState(1128);
					match(ID);
					}
					}
					setState(1131);
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==DOT );
				setState(1133);
				match(LPAREN);
				setState(1142);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 6755511110383632L) != 0) || ((((_la - 69)) & ~0x3f) == 0 && ((1L << (_la - 69)) & 121L) != 0)) {
					{
					setState(1134);
					call_arg();
					setState(1139);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==COMMA) {
						{
						{
						setState(1135);
						match(COMMA);
						setState(1136);
						call_arg();
						}
						}
						setState(1141);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(1144);
				match(RPAREN);
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(1145);
				match(ID);
				setState(1148);
				_errHandler.sync(this);
				_la = _input.LA(1);
				do {
					{
					{
					setState(1146);
					match(DOT);
					setState(1147);
					match(ID);
					}
					}
					setState(1150);
					_errHandler.sync(this);
					_la = _input.LA(1);
				} while ( _la==DOT );
				setState(1152);
				match(LPAREN);
				setState(1161);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 6755511110383632L) != 0) || ((((_la - 69)) & ~0x3f) == 0 && ((1L << (_la - 69)) & 121L) != 0)) {
					{
					setState(1153);
					call_arg();
					setState(1158);
					_errHandler.sync(this);
					_la = _input.LA(1);
					while (_la==COMMA) {
						{
						{
						setState(1154);
						match(COMMA);
						setState(1155);
						call_arg();
						}
						}
						setState(1160);
						_errHandler.sync(this);
						_la = _input.LA(1);
					}
					}
				}

				setState(1163);
				match(RPAREN);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Fun_callContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(JulayParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(JulayParser.RPAREN, 0); }
		public TypeArgsContext typeArgs() {
			return getRuleContext(TypeArgsContext.class,0);
		}
		public List<Call_argContext> call_arg() {
			return getRuleContexts(Call_argContext.class);
		}
		public Call_argContext call_arg(int i) {
			return getRuleContext(Call_argContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JulayParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JulayParser.COMMA, i);
		}
		public Fun_callContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fun_call; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterFun_call(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitFun_call(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitFun_call(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Fun_callContext fun_call() throws RecognitionException {
		Fun_callContext _localctx = new Fun_callContext(_ctx, getState());
		enterRule(_localctx, 138, RULE_fun_call);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1166);
			match(ID);
			setState(1168);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==LT) {
				{
				setState(1167);
				typeArgs();
				}
			}

			setState(1170);
			match(LPAREN);
			setState(1179);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 6755511110383632L) != 0) || ((((_la - 69)) & ~0x3f) == 0 && ((1L << (_la - 69)) & 121L) != 0)) {
				{
				setState(1171);
				call_arg();
				setState(1176);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(1172);
					match(COMMA);
					setState(1173);
					call_arg();
					}
					}
					setState(1178);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(1181);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Call_argContext extends ParserRuleContext {
		public Lambda_exprContext lambda_expr() {
			return getRuleContext(Lambda_exprContext.class,0);
		}
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public Call_argContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_call_arg; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterCall_arg(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitCall_arg(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitCall_arg(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Call_argContext call_arg() throws RecognitionException {
		Call_argContext _localctx = new Call_argContext(_ctx, getState());
		enterRule(_localctx, 140, RULE_call_arg);
		try {
			setState(1185);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,125,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(1183);
				lambda_expr();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(1184);
				expr(0);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Lambda_exprContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(JulayParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(JulayParser.ID, i);
		}
		public TerminalNode ARROW() { return getToken(JulayParser.ARROW, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(JulayParser.LPAREN, 0); }
		public TerminalNode COMMA() { return getToken(JulayParser.COMMA, 0); }
		public TerminalNode RPAREN() { return getToken(JulayParser.RPAREN, 0); }
		public Lambda_exprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_lambda_expr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterLambda_expr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitLambda_expr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitLambda_expr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Lambda_exprContext lambda_expr() throws RecognitionException {
		Lambda_exprContext _localctx = new Lambda_exprContext(_ctx, getState());
		enterRule(_localctx, 142, RULE_lambda_expr);
		try {
			setState(1197);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(1187);
				match(ID);
				setState(1188);
				match(ARROW);
				setState(1189);
				expr(0);
				}
				break;
			case LPAREN:
				enterOuterAlt(_localctx, 2);
				{
				setState(1190);
				match(LPAREN);
				setState(1191);
				match(ID);
				setState(1192);
				match(COMMA);
				setState(1193);
				match(ID);
				setState(1194);
				match(RPAREN);
				setState(1195);
				match(ARROW);
				setState(1196);
				expr(0);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Record_literalContext extends ParserRuleContext {
		public TypeExprContext typeExpr() {
			return getRuleContext(TypeExprContext.class,0);
		}
		public TerminalNode LCURLY() { return getToken(JulayParser.LCURLY, 0); }
		public List<Record_field_assignContext> record_field_assign() {
			return getRuleContexts(Record_field_assignContext.class);
		}
		public Record_field_assignContext record_field_assign(int i) {
			return getRuleContext(Record_field_assignContext.class,i);
		}
		public TerminalNode RCURLY() { return getToken(JulayParser.RCURLY, 0); }
		public List<TerminalNode> COMMA() { return getTokens(JulayParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JulayParser.COMMA, i);
		}
		public Record_literalContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_record_literal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterRecord_literal(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitRecord_literal(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitRecord_literal(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Record_literalContext record_literal() throws RecognitionException {
		Record_literalContext _localctx = new Record_literalContext(_ctx, getState());
		enterRule(_localctx, 144, RULE_record_literal);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1199);
			typeExpr();
			setState(1200);
			match(LCURLY);
			setState(1201);
			record_field_assign();
			setState(1206);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(1202);
				match(COMMA);
				setState(1203);
				record_field_assign();
				}
				}
				setState(1208);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(1209);
			match(RCURLY);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Record_field_assignContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(JulayParser.ID, 0); }
		public TerminalNode ASGN_EQ() { return getToken(JulayParser.ASGN_EQ, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public Record_field_assignContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_record_field_assign; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterRecord_field_assign(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitRecord_field_assign(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitRecord_field_assign(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Record_field_assignContext record_field_assign() throws RecognitionException {
		Record_field_assignContext _localctx = new Record_field_assignContext(_ctx, getState());
		enterRule(_localctx, 146, RULE_record_field_assign);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1211);
			match(ID);
			setState(1212);
			match(ASGN_EQ);
			setState(1213);
			expr(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class Field_accessContext extends ParserRuleContext {
		public TerminalNode THIS() { return getToken(JulayParser.THIS, 0); }
		public List<TerminalNode> DOT() { return getTokens(JulayParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(JulayParser.DOT, i);
		}
		public List<TerminalNode> ID() { return getTokens(JulayParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(JulayParser.ID, i);
		}
		public Field_accessContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_field_access; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).enterField_access(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JulayParserListener ) ((JulayParserListener)listener).exitField_access(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JulayParserVisitor ) return ((JulayParserVisitor<? extends T>)visitor).visitField_access(this);
			else return visitor.visitChildren(this);
		}
	}

	public final Field_accessContext field_access() throws RecognitionException {
		Field_accessContext _localctx = new Field_accessContext(_ctx, getState());
		enterRule(_localctx, 148, RULE_field_access);
		try {
			int _alt;
			setState(1233);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case THIS:
				enterOuterAlt(_localctx, 1);
				{
				setState(1215);
				match(THIS);
				setState(1216);
				match(DOT);
				setState(1217);
				match(ID);
				setState(1222);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,128,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(1218);
						match(DOT);
						setState(1219);
						match(ID);
						}
						} 
					}
					setState(1224);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,128,_ctx);
				}
				}
				break;
			case ID:
				enterOuterAlt(_localctx, 2);
				{
				setState(1225);
				match(ID);
				setState(1230);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,129,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(1226);
						match(DOT);
						setState(1227);
						match(ID);
						}
						} 
					}
					setState(1232);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,129,_ctx);
				}
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 23:
			return system_expr_sempred((System_exprContext)_localctx, predIndex);
		case 59:
			return expr_sempred((ExprContext)_localctx, predIndex);
		case 63:
			return proc_expr_sempred((Proc_exprContext)_localctx, predIndex);
		case 66:
			return index_expr_sempred((Index_exprContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean system_expr_sempred(System_exprContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 3);
		}
		return true;
	}
	private boolean expr_sempred(ExprContext _localctx, int predIndex) {
		switch (predIndex) {
		case 1:
			return precpred(_ctx, 24);
		case 2:
			return precpred(_ctx, 23);
		case 3:
			return precpred(_ctx, 22);
		case 4:
			return precpred(_ctx, 21);
		case 5:
			return precpred(_ctx, 20);
		case 6:
			return precpred(_ctx, 19);
		case 7:
			return precpred(_ctx, 18);
		case 8:
			return precpred(_ctx, 17);
		case 9:
			return precpred(_ctx, 16);
		case 10:
			return precpred(_ctx, 15);
		case 11:
			return precpred(_ctx, 14);
		case 12:
			return precpred(_ctx, 13);
		case 13:
			return precpred(_ctx, 12);
		case 14:
			return precpred(_ctx, 11);
		case 15:
			return precpred(_ctx, 10);
		case 16:
			return precpred(_ctx, 9);
		case 17:
			return precpred(_ctx, 8);
		case 18:
			return precpred(_ctx, 7);
		}
		return true;
	}
	private boolean proc_expr_sempred(Proc_exprContext _localctx, int predIndex) {
		switch (predIndex) {
		case 19:
			return precpred(_ctx, 1);
		}
		return true;
	}
	private boolean index_expr_sempred(Index_exprContext _localctx, int predIndex) {
		switch (predIndex) {
		case 20:
			return precpred(_ctx, 6);
		case 21:
			return precpred(_ctx, 5);
		case 22:
			return precpred(_ctx, 4);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001N\u04d4\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007\"\u0002"+
		"#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007\'\u0002"+
		"(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007,\u0002"+
		"-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u00070\u00021\u00071\u0002"+
		"2\u00072\u00023\u00073\u00024\u00074\u00025\u00075\u00026\u00076\u0002"+
		"7\u00077\u00028\u00078\u00029\u00079\u0002:\u0007:\u0002;\u0007;\u0002"+
		"<\u0007<\u0002=\u0007=\u0002>\u0007>\u0002?\u0007?\u0002@\u0007@\u0002"+
		"A\u0007A\u0002B\u0007B\u0002C\u0007C\u0002D\u0007D\u0002E\u0007E\u0002"+
		"F\u0007F\u0002G\u0007G\u0002H\u0007H\u0002I\u0007I\u0002J\u0007J\u0001"+
		"\u0000\u0001\u0000\u0005\u0000\u0099\b\u0000\n\u0000\f\u0000\u009c\t\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0004\u0002\u00a6\b\u0002\u000b\u0002\f\u0002"+
		"\u00a7\u0001\u0003\u0001\u0003\u0001\u0004\u0003\u0004\u00ad\b\u0004\u0001"+
		"\u0004\u0001\u0004\u0003\u0004\u00b1\b\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0003\u0004\u00b6\b\u0004\u0001\u0004\u0001\u0004\u0003\u0004\u00ba"+
		"\b\u0004\u0001\u0004\u0001\u0004\u0003\u0004\u00be\b\u0004\u0001\u0004"+
		"\u0001\u0004\u0003\u0004\u00c2\b\u0004\u0001\u0004\u0003\u0004\u00c5\b"+
		"\u0004\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0004\u0006\u00cd\b\u0006\u000b\u0006\f\u0006\u00ce\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0003\u0006\u00d4\b\u0006\u0001\u0007\u0001\u0007"+
		"\u0003\u0007\u00d8\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0003\u0007\u00de\b\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0005\b\u00e4"+
		"\b\b\n\b\f\b\u00e7\t\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\t"+
		"\u0005\t\u00ef\b\t\n\t\f\t\u00f2\t\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001"+
		"\n\u0003\n\u00f9\b\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\u000b\u0003\u000b\u0102\b\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\u000b\u0005\u000b\u0108\b\u000b\n\u000b\f\u000b\u010b\t\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0003\u000b\u0112\b\u000b"+
		"\u0001\f\u0001\f\u0001\f\u0003\f\u0117\b\f\u0001\f\u0001\f\u0005\f\u011b"+
		"\b\f\n\f\f\f\u011e\t\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f"+
		"\u0001\f\u0003\f\u0127\b\f\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0005\r\u012f\b\r\n\r\f\r\u0132\t\r\u0001\r\u0001\r\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f\u0001\u000f\u0001"+
		"\u000f\u0005\u000f\u013e\b\u000f\n\u000f\f\u000f\u0141\t\u000f\u0001\u0010"+
		"\u0003\u0010\u0144\b\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0003\u0010\u014e\b\u0010"+
		"\u0001\u0010\u0001\u0010\u0005\u0010\u0152\b\u0010\n\u0010\f\u0010\u0155"+
		"\t\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001"+
		"\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0005\u0010\u0160\b\u0010\n"+
		"\u0010\f\u0010\u0163\t\u0010\u0001\u0010\u0003\u0010\u0166\b\u0010\u0001"+
		"\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0005"+
		"\u0010\u016e\b\u0010\n\u0010\f\u0010\u0171\t\u0010\u0001\u0010\u0003\u0010"+
		"\u0174\b\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0005\u0010\u017e\b\u0010\n\u0010"+
		"\f\u0010\u0181\t\u0010\u0001\u0010\u0003\u0010\u0184\b\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0005\u0010"+
		"\u018c\b\u0010\n\u0010\f\u0010\u018f\t\u0010\u0001\u0010\u0003\u0010\u0192"+
		"\b\u0010\u0003\u0010\u0194\b\u0010\u0001\u0011\u0001\u0011\u0003\u0011"+
		"\u0198\b\u0011\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0005\u0012"+
		"\u019e\b\u0012\n\u0012\f\u0012\u01a1\t\u0012\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0003\u0013\u01a6\b\u0013\u0001\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0015\u0001"+
		"\u0015\u0001\u0015\u0003\u0015\u01b3\b\u0015\u0001\u0015\u0001\u0015\u0001"+
		"\u0015\u0001\u0015\u0003\u0015\u01b9\b\u0015\u0001\u0016\u0001\u0016\u0001"+
		"\u0016\u0001\u0016\u0003\u0016\u01bf\b\u0016\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0003\u0017\u01c4\b\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0005"+
		"\u0017\u01c9\b\u0017\n\u0017\f\u0017\u01cc\t\u0017\u0001\u0018\u0001\u0018"+
		"\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018"+
		"\u0001\u0018\u0001\u0018\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0005\u0019\u01e0\b\u0019"+
		"\n\u0019\f\u0019\u01e3\t\u0019\u0001\u0019\u0003\u0019\u01e6\b\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0003"+
		"\u0019\u01ee\b\u0019\u0001\u001a\u0001\u001a\u0001\u001a\u0003\u001a\u01f3"+
		"\b\u001a\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0003\u001c\u01fe\b\u001c\u0001"+
		"\u001d\u0001\u001d\u0003\u001d\u0202\b\u001d\u0001\u001e\u0001\u001e\u0001"+
		"\u001e\u0001\u001e\u0001\u001e\u0001\u001f\u0001\u001f\u0001\u001f\u0003"+
		"\u001f\u020c\b\u001f\u0001\u001f\u0001\u001f\u0004\u001f\u0210\b\u001f"+
		"\u000b\u001f\f\u001f\u0211\u0001\u001f\u0001\u001f\u0001 \u0001 \u0001"+
		" \u0001 \u0005 \u021a\b \n \f \u021d\t \u0001 \u0001 \u0001!\u0001!\u0001"+
		"!\u0001!\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0003"+
		"\"\u022c\b\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0003\"\u0234"+
		"\b\"\u0001#\u0001#\u0001#\u0001#\u0005#\u023a\b#\n#\f#\u023d\t#\u0003"+
		"#\u023f\b#\u0001$\u0001$\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001"+
		"%\u0001%\u0005%\u024b\b%\n%\f%\u024e\t%\u0001%\u0001%\u0003%\u0252\b%"+
		"\u0001%\u0001%\u0001%\u0001%\u0001%\u0005%\u0259\b%\n%\f%\u025c\t%\u0001"+
		"%\u0001%\u0003%\u0260\b%\u0003%\u0262\b%\u0001&\u0001&\u0001&\u0001&\u0003"+
		"&\u0268\b&\u0001\'\u0001\'\u0001\'\u0001\'\u0001(\u0001(\u0001(\u0001"+
		"(\u0001(\u0001(\u0003(\u0274\b(\u0001)\u0001)\u0001)\u0001)\u0001)\u0003"+
		")\u027b\b)\u0001)\u0001)\u0005)\u027f\b)\n)\f)\u0282\t)\u0001)\u0001)"+
		"\u0001*\u0003*\u0287\b*\u0001*\u0001*\u0001*\u0001*\u0001*\u0003*\u028e"+
		"\b*\u0001*\u0001*\u0005*\u0292\b*\n*\f*\u0295\t*\u0001*\u0001*\u0001+"+
		"\u0003+\u029a\b+\u0001+\u0001+\u0001+\u0001+\u0001+\u0005+\u02a1\b+\n"+
		"+\f+\u02a4\t+\u0001+\u0001+\u0001,\u0001,\u0003,\u02aa\b,\u0001-\u0001"+
		"-\u0003-\u02ae\b-\u0001-\u0001-\u0005-\u02b2\b-\n-\f-\u02b5\t-\u0001-"+
		"\u0001-\u0001.\u0001.\u0001.\u0001.\u0001/\u0001/\u0001/\u0001/\u0001"+
		"/\u0003/\u02c2\b/\u00010\u00010\u00010\u00010\u00010\u00010\u00030\u02ca"+
		"\b0\u00011\u00011\u00011\u00011\u00011\u00011\u00011\u00012\u00012\u0001"+
		"2\u00012\u00013\u00013\u00013\u00053\u02da\b3\n3\f3\u02dd\t3\u00014\u0001"+
		"4\u00014\u00044\u02e2\b4\u000b4\f4\u02e3\u00015\u00015\u00015\u00015\u0001"+
		"6\u00016\u00016\u00016\u00016\u00016\u00016\u00056\u02f1\b6\n6\f6\u02f4"+
		"\t6\u00016\u00016\u00016\u00016\u00056\u02fa\b6\n6\f6\u02fd\t6\u00016"+
		"\u00036\u0300\b6\u00036\u0302\b6\u00017\u00017\u00017\u00017\u00017\u0001"+
		"7\u00017\u00017\u00017\u00017\u00017\u00017\u00017\u00017\u00017\u0001"+
		"7\u00017\u00017\u00017\u00017\u00017\u00017\u00017\u00017\u00017\u0001"+
		"7\u00017\u00037\u031f\b7\u00018\u00018\u00018\u00048\u0324\b8\u000b8\f"+
		"8\u0325\u00019\u00019\u00019\u00049\u032b\b9\u000b9\f9\u032c\u0001:\u0001"+
		":\u0003:\u0331\b:\u0001:\u0001:\u0001:\u0001:\u0005:\u0337\b:\n:\f:\u033a"+
		"\t:\u0003:\u033c\b:\u0001:\u0001:\u0001;\u0001;\u0001;\u0001;\u0001;\u0001"+
		";\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001"+
		";\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001"+
		";\u0001;\u0003;\u035b\b;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0003"+
		";\u0363\b;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001"+
		";\u0001;\u0001;\u0001;\u0001;\u0003;\u0372\b;\u0001;\u0001;\u0001;\u0001"+
		";\u0001;\u0001;\u0004;\u037a\b;\u000b;\f;\u037b\u0001;\u0001;\u0001;\u0001"+
		";\u0001;\u0004;\u0383\b;\u000b;\f;\u0384\u0001;\u0001;\u0001;\u0001;\u0001"+
		";\u0001;\u0005;\u038d\b;\n;\f;\u0390\t;\u0001;\u0001;\u0001;\u0001;\u0001"+
		";\u0001;\u0001;\u0001;\u0001;\u0005;\u039b\b;\n;\f;\u039e\t;\u0001;\u0001"+
		";\u0001;\u0001;\u0001;\u0003;\u03a5\b;\u0001;\u0001;\u0001;\u0001;\u0001"+
		";\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001"+
		";\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001"+
		";\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001"+
		";\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001"+
		";\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0005"+
		";\u03dd\b;\n;\f;\u03e0\t;\u0001<\u0001<\u0001<\u0001<\u0001<\u0001<\u0001"+
		"<\u0003<\u03e9\b<\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0001=\u0003"+
		"=\u03f2\b=\u0001>\u0001>\u0003>\u03f6\b>\u0001?\u0001?\u0001?\u0001?\u0001"+
		"?\u0001?\u0001?\u0003?\u03ff\b?\u0001?\u0001?\u0001?\u0005?\u0404\b?\n"+
		"?\f?\u0407\t?\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@"+
		"\u0001A\u0001A\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0003"+
		"B\u041a\bB\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001"+
		"B\u0001B\u0003B\u0426\bB\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0005"+
		"B\u042e\bB\nB\fB\u0431\tB\u0003B\u0433\bB\u0001B\u0001B\u0001B\u0001B"+
		"\u0001B\u0001B\u0001B\u0003B\u043c\bB\u0001B\u0001B\u0001B\u0003B\u0441"+
		"\bB\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001B\u0001"+
		"B\u0001B\u0001B\u0005B\u044f\bB\nB\fB\u0452\tB\u0003B\u0454\bB\u0001B"+
		"\u0001B\u0001B\u0001B\u0005B\u045a\bB\nB\fB\u045d\tB\u0001C\u0001C\u0001"+
		"C\u0005C\u0462\bC\nC\fC\u0465\tC\u0001D\u0001D\u0001D\u0004D\u046a\bD"+
		"\u000bD\fD\u046b\u0001D\u0001D\u0001D\u0001D\u0005D\u0472\bD\nD\fD\u0475"+
		"\tD\u0003D\u0477\bD\u0001D\u0001D\u0001D\u0001D\u0004D\u047d\bD\u000b"+
		"D\fD\u047e\u0001D\u0001D\u0001D\u0001D\u0005D\u0485\bD\nD\fD\u0488\tD"+
		"\u0003D\u048a\bD\u0001D\u0003D\u048d\bD\u0001E\u0001E\u0003E\u0491\bE"+
		"\u0001E\u0001E\u0001E\u0001E\u0005E\u0497\bE\nE\fE\u049a\tE\u0003E\u049c"+
		"\bE\u0001E\u0001E\u0001F\u0001F\u0003F\u04a2\bF\u0001G\u0001G\u0001G\u0001"+
		"G\u0001G\u0001G\u0001G\u0001G\u0001G\u0001G\u0003G\u04ae\bG\u0001H\u0001"+
		"H\u0001H\u0001H\u0001H\u0005H\u04b5\bH\nH\fH\u04b8\tH\u0001H\u0001H\u0001"+
		"I\u0001I\u0001I\u0001I\u0001J\u0001J\u0001J\u0001J\u0001J\u0005J\u04c5"+
		"\bJ\nJ\fJ\u04c8\tJ\u0001J\u0001J\u0001J\u0005J\u04cd\bJ\nJ\fJ\u04d0\t"+
		"J\u0003J\u04d2\bJ\u0001J\u0000\u0004.v~\u0084K\u0000\u0002\u0004\u0006"+
		"\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,."+
		"02468:<>@BDFHJLNPRTVXZ\\^`bdfhjlnprtvxz|~\u0080\u0082\u0084\u0086\u0088"+
		"\u008a\u008c\u008e\u0090\u0092\u0094\u0000\u0005\u0003\u0000++9;JJ\u0001"+
		"\u000056\u0002\u000022JJ\u0001\u00009;\u0003\u0000\u000b\fHIKK\u0549\u0000"+
		"\u009a\u0001\u0000\u0000\u0000\u0002\u009f\u0001\u0000\u0000\u0000\u0004"+
		"\u00a2\u0001\u0000\u0000\u0000\u0006\u00a9\u0001\u0000\u0000\u0000\b\u00c4"+
		"\u0001\u0000\u0000\u0000\n\u00c6\u0001\u0000\u0000\u0000\f\u00d3\u0001"+
		"\u0000\u0000\u0000\u000e\u00dd\u0001\u0000\u0000\u0000\u0010\u00df\u0001"+
		"\u0000\u0000\u0000\u0012\u00ea\u0001\u0000\u0000\u0000\u0014\u00f5\u0001"+
		"\u0000\u0000\u0000\u0016\u0111\u0001\u0000\u0000\u0000\u0018\u0126\u0001"+
		"\u0000\u0000\u0000\u001a\u0128\u0001\u0000\u0000\u0000\u001c\u0135\u0001"+
		"\u0000\u0000\u0000\u001e\u0139\u0001\u0000\u0000\u0000 \u0193\u0001\u0000"+
		"\u0000\u0000\"\u0197\u0001\u0000\u0000\u0000$\u0199\u0001\u0000\u0000"+
		"\u0000&\u01a5\u0001\u0000\u0000\u0000(\u01a7\u0001\u0000\u0000\u0000*"+
		"\u01b8\u0001\u0000\u0000\u0000,\u01be\u0001\u0000\u0000\u0000.\u01c3\u0001"+
		"\u0000\u0000\u00000\u01cd\u0001\u0000\u0000\u00002\u01ed\u0001\u0000\u0000"+
		"\u00004\u01f2\u0001\u0000\u0000\u00006\u01f4\u0001\u0000\u0000\u00008"+
		"\u01fd\u0001\u0000\u0000\u0000:\u0201\u0001\u0000\u0000\u0000<\u0203\u0001"+
		"\u0000\u0000\u0000>\u0208\u0001\u0000\u0000\u0000@\u0215\u0001\u0000\u0000"+
		"\u0000B\u0220\u0001\u0000\u0000\u0000D\u0233\u0001\u0000\u0000\u0000F"+
		"\u023e\u0001\u0000\u0000\u0000H\u0240\u0001\u0000\u0000\u0000J\u0261\u0001"+
		"\u0000\u0000\u0000L\u0267\u0001\u0000\u0000\u0000N\u0269\u0001\u0000\u0000"+
		"\u0000P\u026d\u0001\u0000\u0000\u0000R\u0275\u0001\u0000\u0000\u0000T"+
		"\u0286\u0001\u0000\u0000\u0000V\u0299\u0001\u0000\u0000\u0000X\u02a9\u0001"+
		"\u0000\u0000\u0000Z\u02ab\u0001\u0000\u0000\u0000\\\u02b8\u0001\u0000"+
		"\u0000\u0000^\u02c1\u0001\u0000\u0000\u0000`\u02c9\u0001\u0000\u0000\u0000"+
		"b\u02cb\u0001\u0000\u0000\u0000d\u02d2\u0001\u0000\u0000\u0000f\u02d6"+
		"\u0001\u0000\u0000\u0000h\u02de\u0001\u0000\u0000\u0000j\u02e5\u0001\u0000"+
		"\u0000\u0000l\u0301\u0001\u0000\u0000\u0000n\u031e\u0001\u0000\u0000\u0000"+
		"p\u0320\u0001\u0000\u0000\u0000r\u0327\u0001\u0000\u0000\u0000t\u032e"+
		"\u0001\u0000\u0000\u0000v\u03a4\u0001\u0000\u0000\u0000x\u03e8\u0001\u0000"+
		"\u0000\u0000z\u03f1\u0001\u0000\u0000\u0000|\u03f5\u0001\u0000\u0000\u0000"+
		"~\u03fe\u0001\u0000\u0000\u0000\u0080\u0408\u0001\u0000\u0000\u0000\u0082"+
		"\u0410\u0001\u0000\u0000\u0000\u0084\u0440\u0001\u0000\u0000\u0000\u0086"+
		"\u045e\u0001\u0000\u0000\u0000\u0088\u048c\u0001\u0000\u0000\u0000\u008a"+
		"\u048e\u0001\u0000\u0000\u0000\u008c\u04a1\u0001\u0000\u0000\u0000\u008e"+
		"\u04ad\u0001\u0000\u0000\u0000\u0090\u04af\u0001\u0000\u0000\u0000\u0092"+
		"\u04bb\u0001\u0000\u0000\u0000\u0094\u04d1\u0001\u0000\u0000\u0000\u0096"+
		"\u0099\u0003\u0002\u0001\u0000\u0097\u0099\u0003\b\u0004\u0000\u0098\u0096"+
		"\u0001\u0000\u0000\u0000\u0098\u0097\u0001\u0000\u0000\u0000\u0099\u009c"+
		"\u0001\u0000\u0000\u0000\u009a\u0098\u0001\u0000\u0000\u0000\u009a\u009b"+
		"\u0001\u0000\u0000\u0000\u009b\u009d\u0001\u0000\u0000\u0000\u009c\u009a"+
		"\u0001\u0000\u0000\u0000\u009d\u009e\u0005\u0000\u0000\u0001\u009e\u0001"+
		"\u0001\u0000\u0000\u0000\u009f\u00a0\u0005(\u0000\u0000\u00a0\u00a1\u0003"+
		"\u0004\u0002\u0000\u00a1\u0003\u0001\u0000\u0000\u0000\u00a2\u00a5\u0003"+
		"\u0006\u0003\u0000\u00a3\u00a4\u0005\u0002\u0000\u0000\u00a4\u00a6\u0003"+
		"\u0006\u0003\u0000\u00a5\u00a3\u0001\u0000\u0000\u0000\u00a6\u00a7\u0001"+
		"\u0000\u0000\u0000\u00a7\u00a5\u0001\u0000\u0000\u0000\u00a7\u00a8\u0001"+
		"\u0000\u0000\u0000\u00a8\u0005\u0001\u0000\u0000\u0000\u00a9\u00aa\u0007"+
		"\u0000\u0000\u0000\u00aa\u0007\u0001\u0000\u0000\u0000\u00ab\u00ad\u0005"+
		")\u0000\u0000\u00ac\u00ab\u0001\u0000\u0000\u0000\u00ac\u00ad\u0001\u0000"+
		"\u0000\u0000\u00ad\u00ae\u0001\u0000\u0000\u0000\u00ae\u00c5\u0003\u0016"+
		"\u000b\u0000\u00af\u00b1\u0005)\u0000\u0000\u00b0\u00af\u0001\u0000\u0000"+
		"\u0000\u00b0\u00b1\u0001\u0000\u0000\u0000\u00b1\u00b2\u0001\u0000\u0000"+
		"\u0000\u00b2\u00c5\u0003\u0018\f\u0000\u00b3\u00c5\u0003\u001e\u000f\u0000"+
		"\u00b4\u00b6\u0005)\u0000\u0000\u00b5\u00b4\u0001\u0000\u0000\u0000\u00b5"+
		"\u00b6\u0001\u0000\u0000\u0000\u00b6\u00b7\u0001\u0000\u0000\u0000\u00b7"+
		"\u00c5\u0003 \u0010\u0000\u00b8\u00ba\u0005)\u0000\u0000\u00b9\u00b8\u0001"+
		"\u0000\u0000\u0000\u00b9\u00ba\u0001\u0000\u0000\u0000\u00ba\u00bb\u0001"+
		"\u0000\u0000\u0000\u00bb\u00c5\u0003<\u001e\u0000\u00bc\u00be\u0005)\u0000"+
		"\u0000\u00bd\u00bc\u0001\u0000\u0000\u0000\u00bd\u00be\u0001\u0000\u0000"+
		"\u0000\u00be\u00bf\u0001\u0000\u0000\u0000\u00bf\u00c5\u0003>\u001f\u0000"+
		"\u00c0\u00c2\u0005)\u0000\u0000\u00c1\u00c0\u0001\u0000\u0000\u0000\u00c1"+
		"\u00c2\u0001\u0000\u0000\u0000\u00c2\u00c3\u0001\u0000\u0000\u0000\u00c3"+
		"\u00c5\u0003\u0014\n\u0000\u00c4\u00ac\u0001\u0000\u0000\u0000\u00c4\u00b0"+
		"\u0001\u0000\u0000\u0000\u00c4\u00b3\u0001\u0000\u0000\u0000\u00c4\u00b5"+
		"\u0001\u0000\u0000\u0000\u00c4\u00b9\u0001\u0000\u0000\u0000\u00c4\u00bd"+
		"\u0001\u0000\u0000\u0000\u00c4\u00c1\u0001\u0000\u0000\u0000\u00c5\t\u0001"+
		"\u0000\u0000\u0000\u00c6\u00c7\u0003\f\u0006\u0000\u00c7\u000b\u0001\u0000"+
		"\u0000\u0000\u00c8\u00c9\u0005\u0004\u0000\u0000\u00c9\u00cc\u0003\n\u0005"+
		"\u0000\u00ca\u00cb\u0005\u0001\u0000\u0000\u00cb\u00cd\u0003\n\u0005\u0000"+
		"\u00cc\u00ca\u0001\u0000\u0000\u0000\u00cd\u00ce\u0001\u0000\u0000\u0000"+
		"\u00ce\u00cc\u0001\u0000\u0000\u0000\u00ce\u00cf\u0001\u0000\u0000\u0000"+
		"\u00cf\u00d0\u0001\u0000\u0000\u0000\u00d0\u00d1\u0005\u0005\u0000\u0000"+
		"\u00d1\u00d4\u0001\u0000\u0000\u0000\u00d2\u00d4\u0003\u000e\u0007\u0000"+
		"\u00d3\u00c8\u0001\u0000\u0000\u0000\u00d3\u00d2\u0001\u0000\u0000\u0000"+
		"\u00d4\r\u0001\u0000\u0000\u0000\u00d5\u00d7\u0005J\u0000\u0000\u00d6"+
		"\u00d8\u0003\u0010\b\u0000\u00d7\u00d6\u0001\u0000\u0000\u0000\u00d7\u00d8"+
		"\u0001\u0000\u0000\u0000\u00d8\u00de\u0001\u0000\u0000\u0000\u00d9\u00da"+
		"\u0005\u0004\u0000\u0000\u00da\u00db\u0003\n\u0005\u0000\u00db\u00dc\u0005"+
		"\u0005\u0000\u0000\u00dc\u00de\u0001\u0000\u0000\u0000\u00dd\u00d5\u0001"+
		"\u0000\u0000\u0000\u00dd\u00d9\u0001\u0000\u0000\u0000\u00de\u000f\u0001"+
		"\u0000\u0000\u0000\u00df\u00e0\u0005\u0017\u0000\u0000\u00e0\u00e5\u0003"+
		"\n\u0005\u0000\u00e1\u00e2\u0005\u0001\u0000\u0000\u00e2\u00e4\u0003\n"+
		"\u0005\u0000\u00e3\u00e1\u0001\u0000\u0000\u0000\u00e4\u00e7\u0001\u0000"+
		"\u0000\u0000\u00e5\u00e3\u0001\u0000\u0000\u0000\u00e5\u00e6\u0001\u0000"+
		"\u0000\u0000\u00e6\u00e8\u0001\u0000\u0000\u0000\u00e7\u00e5\u0001\u0000"+
		"\u0000\u0000\u00e8\u00e9\u0005\u0019\u0000\u0000\u00e9\u0011\u0001\u0000"+
		"\u0000\u0000\u00ea\u00eb\u0005\u0017\u0000\u0000\u00eb\u00f0\u0005J\u0000"+
		"\u0000\u00ec\u00ed\u0005\u0001\u0000\u0000\u00ed\u00ef\u0005J\u0000\u0000"+
		"\u00ee\u00ec\u0001\u0000\u0000\u0000\u00ef\u00f2\u0001\u0000\u0000\u0000"+
		"\u00f0\u00ee\u0001\u0000\u0000\u0000\u00f0\u00f1\u0001\u0000\u0000\u0000"+
		"\u00f1\u00f3\u0001\u0000\u0000\u0000\u00f2\u00f0\u0001\u0000\u0000\u0000"+
		"\u00f3\u00f4\u0005\u0019\u0000\u0000\u00f4\u0013\u0001\u0000\u0000\u0000"+
		"\u00f5\u00f6\u0005A\u0000\u0000\u00f6\u00f8\u0005J\u0000\u0000\u00f7\u00f9"+
		"\u0003\u0012\t\u0000\u00f8\u00f7\u0001\u0000\u0000\u0000\u00f8\u00f9\u0001"+
		"\u0000\u0000\u0000\u00f9\u00fa\u0001\u0000\u0000\u0000\u00fa\u00fb\u0003"+
		"Z-\u0000\u00fb\u00fc\u0005\u0003\u0000\u0000\u00fc\u00fd\u0003\n\u0005"+
		"\u0000\u00fd\u00fe\u0005\u001b\u0000\u0000\u00fe\u00ff\u0003v;\u0000\u00ff"+
		"\u0015\u0001\u0000\u0000\u0000\u0100\u0102\u0005+\u0000\u0000\u0101\u0100"+
		"\u0001\u0000\u0000\u0000\u0101\u0102\u0001\u0000\u0000\u0000\u0102\u0103"+
		"\u0001\u0000\u0000\u0000\u0103\u0104\u0005,\u0000\u0000\u0104\u0105\u0005"+
		"J\u0000\u0000\u0105\u0109\u0005\b\u0000\u0000\u0106\u0108\u0003L&\u0000"+
		"\u0107\u0106\u0001\u0000\u0000\u0000\u0108\u010b\u0001\u0000\u0000\u0000"+
		"\u0109\u0107\u0001\u0000\u0000\u0000\u0109\u010a\u0001\u0000\u0000\u0000"+
		"\u010a\u010c\u0001\u0000\u0000\u0000\u010b\u0109\u0001\u0000\u0000\u0000"+
		"\u010c\u0112\u0005\t\u0000\u0000\u010d\u010e\u0005,\u0000\u0000\u010e"+
		"\u010f\u0005J\u0000\u0000\u010f\u0110\u0005\u001e\u0000\u0000\u0110\u0112"+
		"\u0003~?\u0000\u0111\u0101\u0001\u0000\u0000\u0000\u0111\u010d\u0001\u0000"+
		"\u0000\u0000\u0112\u0017\u0001\u0000\u0000\u0000\u0113\u0114\u0005*\u0000"+
		"\u0000\u0114\u0116\u0005J\u0000\u0000\u0115\u0117\u0003\u0012\t\u0000"+
		"\u0116\u0115\u0001\u0000\u0000\u0000\u0116\u0117\u0001\u0000\u0000\u0000"+
		"\u0117\u0118\u0001\u0000\u0000\u0000\u0118\u011c\u0005\b\u0000\u0000\u0119"+
		"\u011b\u0003N\'\u0000\u011a\u0119\u0001\u0000\u0000\u0000\u011b\u011e"+
		"\u0001\u0000\u0000\u0000\u011c\u011a\u0001\u0000\u0000\u0000\u011c\u011d"+
		"\u0001\u0000\u0000\u0000\u011d\u011f\u0001\u0000\u0000\u0000\u011e\u011c"+
		"\u0001\u0000\u0000\u0000\u011f\u0127\u0005\t\u0000\u0000\u0120\u0121\u0005"+
		"*\u0000\u0000\u0121\u0122\u0005J\u0000\u0000\u0122\u0123\u0005\u001e\u0000"+
		"\u0000\u0123\u0127\u0003\n\u0005\u0000\u0124\u0125\u0005*\u0000\u0000"+
		"\u0125\u0127\u0005J\u0000\u0000\u0126\u0113\u0001\u0000\u0000\u0000\u0126"+
		"\u0120\u0001\u0000\u0000\u0000\u0126\u0124\u0001\u0000\u0000\u0000\u0127"+
		"\u0019\u0001\u0000\u0000\u0000\u0128\u0129\u0005J\u0000\u0000\u0129\u012a"+
		"\u0005\u001e\u0000\u0000\u012a\u012b\u0005\b\u0000\u0000\u012b\u0130\u0003"+
		"\u0082A\u0000\u012c\u012d\u0005\u0001\u0000\u0000\u012d\u012f\u0003\u0082"+
		"A\u0000\u012e\u012c\u0001\u0000\u0000\u0000\u012f\u0132\u0001\u0000\u0000"+
		"\u0000\u0130\u012e\u0001\u0000\u0000\u0000\u0130\u0131\u0001\u0000\u0000"+
		"\u0000\u0131\u0133\u0001\u0000\u0000\u0000\u0132\u0130\u0001\u0000\u0000"+
		"\u0000\u0133\u0134\u0005\t\u0000\u0000\u0134\u001b\u0001\u0000\u0000\u0000"+
		"\u0135\u0136\u0005J\u0000\u0000\u0136\u0137\u0005\u001e\u0000\u0000\u0137"+
		"\u0138\u0003v;\u0000\u0138\u001d\u0001\u0000\u0000\u0000\u0139\u013a\u0005"+
		"-\u0000\u0000\u013a\u013f\u0005J\u0000\u0000\u013b\u013c\u0005\u0001\u0000"+
		"\u0000\u013c\u013e\u0005J\u0000\u0000\u013d\u013b\u0001\u0000\u0000\u0000"+
		"\u013e\u0141\u0001\u0000\u0000\u0000\u013f\u013d\u0001\u0000\u0000\u0000"+
		"\u013f\u0140\u0001\u0000\u0000\u0000\u0140\u001f\u0001\u0000\u0000\u0000"+
		"\u0141\u013f\u0001\u0000\u0000\u0000\u0142\u0144\u0005+\u0000\u0000\u0143"+
		"\u0142\u0001\u0000\u0000\u0000\u0143\u0144\u0001\u0000\u0000\u0000\u0144"+
		"\u0145\u0001\u0000\u0000\u0000\u0145\u0146\u0005.\u0000\u0000\u0146\u014d"+
		"\u0005J\u0000\u0000\u0147\u0148\u0005\u0006\u0000\u0000\u0148\u0149\u0005"+
		"J\u0000\u0000\u0149\u014a\u0005\u0003\u0000\u0000\u014a\u014b\u0003\n"+
		"\u0005\u0000\u014b\u014c\u0005\u0007\u0000\u0000\u014c\u014e\u0001\u0000"+
		"\u0000\u0000\u014d\u0147\u0001\u0000\u0000\u0000\u014d\u014e\u0001\u0000"+
		"\u0000\u0000\u014e\u014f\u0001\u0000\u0000\u0000\u014f\u0153\u0005\b\u0000"+
		"\u0000\u0150\u0152\u0003&\u0013\u0000\u0151\u0150\u0001\u0000\u0000\u0000"+
		"\u0152\u0155\u0001\u0000\u0000\u0000\u0153\u0151\u0001\u0000\u0000\u0000"+
		"\u0153\u0154\u0001\u0000\u0000\u0000\u0154\u0156\u0001\u0000\u0000\u0000"+
		"\u0155\u0153\u0001\u0000\u0000\u0000\u0156\u0194\u0005\t\u0000\u0000\u0157"+
		"\u0158\u0005.\u0000\u0000\u0158\u0159\u0005J\u0000\u0000\u0159\u015a\u0005"+
		"\u001e\u0000\u0000\u015a\u015b\u0005J\u0000\u0000\u015b\u015c\u0005\u000e"+
		"\u0000\u0000\u015c\u0165\u0003(\u0014\u0000\u015d\u0161\u0005\b\u0000"+
		"\u0000\u015e\u0160\u0003\"\u0011\u0000\u015f\u015e\u0001\u0000\u0000\u0000"+
		"\u0160\u0163\u0001\u0000\u0000\u0000\u0161\u015f\u0001\u0000\u0000\u0000"+
		"\u0161\u0162\u0001\u0000\u0000\u0000\u0162\u0164\u0001\u0000\u0000\u0000"+
		"\u0163\u0161\u0001\u0000\u0000\u0000\u0164\u0166\u0005\t\u0000\u0000\u0165"+
		"\u015d\u0001\u0000\u0000\u0000\u0165\u0166\u0001\u0000\u0000\u0000\u0166"+
		"\u0194\u0001\u0000\u0000\u0000\u0167\u0168\u0005.\u0000\u0000\u0168\u0169"+
		"\u0005J\u0000\u0000\u0169\u016a\u0005\u001e\u0000\u0000\u016a\u0173\u0003"+
		"(\u0014\u0000\u016b\u016f\u0005\b\u0000\u0000\u016c\u016e\u0003\"\u0011"+
		"\u0000\u016d\u016c\u0001\u0000\u0000\u0000\u016e\u0171\u0001\u0000\u0000"+
		"\u0000\u016f\u016d\u0001\u0000\u0000\u0000\u016f\u0170\u0001\u0000\u0000"+
		"\u0000\u0170\u0172\u0001\u0000\u0000\u0000\u0171\u016f\u0001\u0000\u0000"+
		"\u0000\u0172\u0174\u0005\t\u0000\u0000\u0173\u016b\u0001\u0000\u0000\u0000"+
		"\u0173\u0174\u0001\u0000\u0000\u0000\u0174\u0194\u0001\u0000\u0000\u0000"+
		"\u0175\u0176\u0005.\u0000\u0000\u0176\u0177\u0005J\u0000\u0000\u0177\u0178"+
		"\u0005\u001e\u0000\u0000\u0178\u0179\u0003.\u0017\u0000\u0179\u017a\u0005"+
		"\u000e\u0000\u0000\u017a\u0183\u0003v;\u0000\u017b\u017f\u0005\b\u0000"+
		"\u0000\u017c\u017e\u0003\"\u0011\u0000\u017d\u017c\u0001\u0000\u0000\u0000"+
		"\u017e\u0181\u0001\u0000\u0000\u0000\u017f\u017d\u0001\u0000\u0000\u0000"+
		"\u017f\u0180\u0001\u0000\u0000\u0000\u0180\u0182\u0001\u0000\u0000\u0000"+
		"\u0181\u017f\u0001\u0000\u0000\u0000\u0182\u0184\u0005\t\u0000\u0000\u0183"+
		"\u017b\u0001\u0000\u0000\u0000\u0183\u0184\u0001\u0000\u0000\u0000\u0184"+
		"\u0194\u0001\u0000\u0000\u0000\u0185\u0186\u0005.\u0000\u0000\u0186\u0187"+
		"\u0005J\u0000\u0000\u0187\u0188\u0005\u001e\u0000\u0000\u0188\u0191\u0003"+
		".\u0017\u0000\u0189\u018d\u0005\b\u0000\u0000\u018a\u018c\u0003\"\u0011"+
		"\u0000\u018b\u018a\u0001\u0000\u0000\u0000\u018c\u018f\u0001\u0000\u0000"+
		"\u0000\u018d\u018b\u0001\u0000\u0000\u0000\u018d\u018e\u0001\u0000\u0000"+
		"\u0000\u018e\u0190\u0001\u0000\u0000\u0000\u018f\u018d\u0001\u0000\u0000"+
		"\u0000\u0190\u0192\u0005\t\u0000\u0000\u0191\u0189\u0001\u0000\u0000\u0000"+
		"\u0191\u0192\u0001\u0000\u0000\u0000\u0192\u0194\u0001\u0000\u0000\u0000"+
		"\u0193\u0143\u0001\u0000\u0000\u0000\u0193\u0157\u0001\u0000\u0000\u0000"+
		"\u0193\u0167\u0001\u0000\u0000\u0000\u0193\u0175\u0001\u0000\u0000\u0000"+
		"\u0193\u0185\u0001\u0000\u0000\u0000\u0194!\u0001\u0000\u0000\u0000\u0195"+
		"\u0198\u0003$\u0012\u0000\u0196\u0198\u00034\u001a\u0000\u0197\u0195\u0001"+
		"\u0000\u0000\u0000\u0197\u0196\u0001\u0000\u0000\u0000\u0198#\u0001\u0000"+
		"\u0000\u0000\u0199\u019a\u0005G\u0000\u0000\u019a\u019f\u0005J\u0000\u0000"+
		"\u019b\u019c\u0005\u0001\u0000\u0000\u019c\u019e\u0005J\u0000\u0000\u019d"+
		"\u019b\u0001\u0000\u0000\u0000\u019e\u01a1\u0001\u0000\u0000\u0000\u019f"+
		"\u019d\u0001\u0000\u0000\u0000\u019f\u01a0\u0001\u0000\u0000\u0000\u01a0"+
		"%\u0001\u0000\u0000\u0000\u01a1\u019f\u0001\u0000\u0000\u0000\u01a2\u01a6"+
		"\u0003L&\u0000\u01a3\u01a6\u0003\u001a\r\u0000\u01a4\u01a6\u0003\u001c"+
		"\u000e\u0000\u01a5\u01a2\u0001\u0000\u0000\u0000\u01a5\u01a3\u0001\u0000"+
		"\u0000\u0000\u01a5\u01a4\u0001\u0000\u0000\u0000\u01a6\'\u0001\u0000\u0000"+
		"\u0000\u01a7\u01a8\u0005\u0017\u0000\u0000\u01a8\u01a9\u0003*\u0015\u0000"+
		"\u01a9\u01aa\u0005\u0019\u0000\u0000\u01aa\u01ab\u0003.\u0017\u0000\u01ab"+
		"\u01ac\u0005\u0017\u0000\u0000\u01ac\u01ad\u0003,\u0016\u0000\u01ad\u01ae"+
		"\u0005\u0019\u0000\u0000\u01ae)\u0001\u0000\u0000\u0000\u01af\u01b2\u0005"+
		"\u000b\u0000\u0000\u01b0\u01b1\u0005\u0001\u0000\u0000\u01b1\u01b3\u0005"+
		"J\u0000\u0000\u01b2\u01b0\u0001\u0000\u0000\u0000\u01b2\u01b3\u0001\u0000"+
		"\u0000\u0000\u01b3\u01b9\u0001\u0000\u0000\u0000\u01b4\u01b5\u0005J\u0000"+
		"\u0000\u01b5\u01b6\u0005\u0001\u0000\u0000\u01b6\u01b9\u0005J\u0000\u0000"+
		"\u01b7\u01b9\u0003.\u0017\u0000\u01b8\u01af\u0001\u0000\u0000\u0000\u01b8"+
		"\u01b4\u0001\u0000\u0000\u0000\u01b8\u01b7\u0001\u0000\u0000\u0000\u01b9"+
		"+\u0001\u0000\u0000\u0000\u01ba\u01bb\u0005J\u0000\u0000\u01bb\u01bc\u0005"+
		"\u0001\u0000\u0000\u01bc\u01bf\u0005J\u0000\u0000\u01bd\u01bf\u0003v;"+
		"\u0000\u01be\u01ba\u0001\u0000\u0000\u0000\u01be\u01bd\u0001\u0000\u0000"+
		"\u0000\u01bf-\u0001\u0000\u0000\u0000\u01c0\u01c1\u0006\u0017\uffff\uffff"+
		"\u0000\u01c1\u01c4\u00030\u0018\u0000\u01c2\u01c4\u00032\u0019\u0000\u01c3"+
		"\u01c0\u0001\u0000\u0000\u0000\u01c3\u01c2\u0001\u0000\u0000\u0000\u01c4"+
		"\u01ca\u0001\u0000\u0000\u0000\u01c5\u01c6\n\u0003\u0000\u0000\u01c6\u01c7"+
		"\u0005\n\u0000\u0000\u01c7\u01c9\u0003.\u0017\u0004\u01c8\u01c5\u0001"+
		"\u0000\u0000\u0000\u01c9\u01cc\u0001\u0000\u0000\u0000\u01ca\u01c8\u0001"+
		"\u0000\u0000\u0000\u01ca\u01cb\u0001\u0000\u0000\u0000\u01cb/\u0001\u0000"+
		"\u0000\u0000\u01cc\u01ca\u0001\u0000\u0000\u0000\u01cd\u01ce\u0005D\u0000"+
		"\u0000\u01ce\u01cf\u0005\u0004\u0000\u0000\u01cf\u01d0\u0005J\u0000\u0000"+
		"\u01d0\u01d1\u0005\u0003\u0000\u0000\u01d1\u01d2\u0003\n\u0005\u0000\u01d2"+
		"\u01d3\u0005\u0005\u0000\u0000\u01d3\u01d4\u0005\b\u0000\u0000\u01d4\u01d5"+
		"\u0003.\u0017\u0000\u01d5\u01d6\u0005\t\u0000\u0000\u01d61\u0001\u0000"+
		"\u0000\u0000\u01d7\u01d8\u00038\u001c\u0000\u01d8\u01d9\u0005\u0006\u0000"+
		"\u0000\u01d9\u01da\u0005J\u0000\u0000\u01da\u01db\u0005\u0003\u0000\u0000"+
		"\u01db\u01dc\u0003\n\u0005\u0000\u01dc\u01e5\u0005\u0007\u0000\u0000\u01dd"+
		"\u01e1\u0005\b\u0000\u0000\u01de\u01e0\u00034\u001a\u0000\u01df\u01de"+
		"\u0001\u0000\u0000\u0000\u01e0\u01e3\u0001\u0000\u0000\u0000\u01e1\u01df"+
		"\u0001\u0000\u0000\u0000\u01e1\u01e2\u0001\u0000\u0000\u0000\u01e2\u01e4"+
		"\u0001\u0000\u0000\u0000\u01e3\u01e1\u0001\u0000\u0000\u0000\u01e4\u01e6"+
		"\u0005\t\u0000\u0000\u01e5\u01dd\u0001\u0000\u0000\u0000\u01e5\u01e6\u0001"+
		"\u0000\u0000\u0000\u01e6\u01ee\u0001\u0000\u0000\u0000\u01e7\u01e8\u0003"+
		"8\u001c\u0000\u01e8\u01e9\u0005\u0006\u0000\u0000\u01e9\u01ea\u0005J\u0000"+
		"\u0000\u01ea\u01eb\u0005\u0007\u0000\u0000\u01eb\u01ee\u0001\u0000\u0000"+
		"\u0000\u01ec\u01ee\u00038\u001c\u0000\u01ed\u01d7\u0001\u0000\u0000\u0000"+
		"\u01ed\u01e7\u0001\u0000\u0000\u0000\u01ed\u01ec\u0001\u0000\u0000\u0000"+
		"\u01ee3\u0001\u0000\u0000\u0000\u01ef\u01f3\u00036\u001b\u0000\u01f0\u01f3"+
		"\u0003\u001a\r\u0000\u01f1\u01f3\u0003\u001c\u000e\u0000\u01f2\u01ef\u0001"+
		"\u0000\u0000\u0000\u01f2\u01f0\u0001\u0000\u0000\u0000\u01f2\u01f1\u0001"+
		"\u0000\u0000\u0000\u01f35\u0001\u0000\u0000\u0000\u01f4\u01f5\u0005F\u0000"+
		"\u0000\u01f5\u01f6\u0005\u0003\u0000\u0000\u01f6\u01f7\u0003v;\u0000\u01f7"+
		"7\u0001\u0000\u0000\u0000\u01f8\u01fe\u0003:\u001d\u0000\u01f9\u01fa\u0005"+
		"\u0004\u0000\u0000\u01fa\u01fb\u0003.\u0017\u0000\u01fb\u01fc\u0005\u0005"+
		"\u0000\u0000\u01fc\u01fe\u0001\u0000\u0000\u0000\u01fd\u01f8\u0001\u0000"+
		"\u0000\u0000\u01fd\u01f9\u0001\u0000\u0000\u0000\u01fe9\u0001\u0000\u0000"+
		"\u0000\u01ff\u0202\u0003\u0004\u0002\u0000\u0200\u0202\u0005J\u0000\u0000"+
		"\u0201\u01ff\u0001\u0000\u0000\u0000\u0201\u0200\u0001\u0000\u0000\u0000"+
		"\u0202;\u0001\u0000\u0000\u0000\u0203\u0204\u0005/\u0000\u0000\u0204\u0205"+
		"\u0005J\u0000\u0000\u0205\u0206\u0005\u001e\u0000\u0000\u0206\u0207\u0003"+
		"v;\u0000\u0207=\u0001\u0000\u0000\u0000\u0208\u0209\u00050\u0000\u0000"+
		"\u0209\u020b\u0005J\u0000\u0000\u020a\u020c\u0003@ \u0000\u020b\u020a"+
		"\u0001\u0000\u0000\u0000\u020b\u020c\u0001\u0000\u0000\u0000\u020c\u020d"+
		"\u0001\u0000\u0000\u0000\u020d\u020f\u0005\b\u0000\u0000\u020e\u0210\u0003"+
		"D\"\u0000\u020f\u020e\u0001\u0000\u0000\u0000\u0210\u0211\u0001\u0000"+
		"\u0000\u0000\u0211\u020f\u0001\u0000\u0000\u0000\u0211\u0212\u0001\u0000"+
		"\u0000\u0000\u0212\u0213\u0001\u0000\u0000\u0000\u0213\u0214\u0005\t\u0000"+
		"\u0000\u0214?\u0001\u0000\u0000\u0000\u0215\u0216\u0005\u0004\u0000\u0000"+
		"\u0216\u021b\u0003B!\u0000\u0217\u0218\u0005\u0001\u0000\u0000\u0218\u021a"+
		"\u0003B!\u0000\u0219\u0217\u0001\u0000\u0000\u0000\u021a\u021d\u0001\u0000"+
		"\u0000\u0000\u021b\u0219\u0001\u0000\u0000\u0000\u021b\u021c\u0001\u0000"+
		"\u0000\u0000\u021c\u021e\u0001\u0000\u0000\u0000\u021d\u021b\u0001\u0000"+
		"\u0000\u0000\u021e\u021f\u0005\u0005\u0000\u0000\u021fA\u0001\u0000\u0000"+
		"\u0000\u0220\u0221\u0005J\u0000\u0000\u0221\u0222\u0005\u0003\u0000\u0000"+
		"\u0222\u0223\u0003\n\u0005\u0000\u0223C\u0001\u0000\u0000\u0000\u0224"+
		"\u0225\u00052\u0000\u0000\u0225\u0234\u0003v;\u0000\u0226\u0227\u0005"+
		"1\u0000\u0000\u0227\u022b\u0005J\u0000\u0000\u0228\u0229\u0005\u0006\u0000"+
		"\u0000\u0229\u022a\u0005J\u0000\u0000\u022a\u022c\u0005\u0007\u0000\u0000"+
		"\u022b\u0228\u0001\u0000\u0000\u0000\u022b\u022c\u0001\u0000\u0000\u0000"+
		"\u022c\u022d\u0001\u0000\u0000\u0000\u022d\u022e\u0005\u0004\u0000\u0000"+
		"\u022e\u022f\u0003F#\u0000\u022f\u0230\u0005\u0005\u0000\u0000\u0230\u0231"+
		"\u0005\u001e\u0000\u0000\u0231\u0232\u0003J%\u0000\u0232\u0234\u0001\u0000"+
		"\u0000\u0000\u0233\u0224\u0001\u0000\u0000\u0000\u0233\u0226\u0001\u0000"+
		"\u0000\u0000\u0234E\u0001\u0000\u0000\u0000\u0235\u023f\u0001\u0000\u0000"+
		"\u0000\u0236\u023b\u0003H$\u0000\u0237\u0238\u0005\u0001\u0000\u0000\u0238"+
		"\u023a\u0003H$\u0000\u0239\u0237\u0001\u0000\u0000\u0000\u023a\u023d\u0001"+
		"\u0000\u0000\u0000\u023b\u0239\u0001\u0000\u0000\u0000\u023b\u023c\u0001"+
		"\u0000\u0000\u0000\u023c\u023f\u0001\u0000\u0000\u0000\u023d\u023b\u0001"+
		"\u0000\u0000\u0000\u023e\u0235\u0001\u0000\u0000\u0000\u023e\u0236\u0001"+
		"\u0000\u0000\u0000\u023fG\u0001\u0000\u0000\u0000\u0240\u0241\u0005J\u0000"+
		"\u0000\u0241I\u0001\u0000\u0000\u0000\u0242\u0262\u0005\u000b\u0000\u0000"+
		"\u0243\u0262\u0005\f\u0000\u0000\u0244\u0245\u0005\u0011\u0000\u0000\u0245"+
		"\u0251\u0005J\u0000\u0000\u0246\u0247\u0005\u0004\u0000\u0000\u0247\u024c"+
		"\u0003v;\u0000\u0248\u0249\u0005\u0001\u0000\u0000\u0249\u024b\u0003v"+
		";\u0000\u024a\u0248\u0001\u0000\u0000\u0000\u024b\u024e\u0001\u0000\u0000"+
		"\u0000\u024c\u024a\u0001\u0000\u0000\u0000\u024c\u024d\u0001\u0000\u0000"+
		"\u0000\u024d\u024f\u0001\u0000\u0000\u0000\u024e\u024c\u0001\u0000\u0000"+
		"\u0000\u024f\u0250\u0005\u0005\u0000\u0000\u0250\u0252\u0001\u0000\u0000"+
		"\u0000\u0251\u0246\u0001\u0000\u0000\u0000\u0251\u0252\u0001\u0000\u0000"+
		"\u0000\u0252\u0262\u0001\u0000\u0000\u0000\u0253\u025f\u0005J\u0000\u0000"+
		"\u0254\u0255\u0005\u0004\u0000\u0000\u0255\u025a\u0003v;\u0000\u0256\u0257"+
		"\u0005\u0001\u0000\u0000\u0257\u0259\u0003v;\u0000\u0258\u0256\u0001\u0000"+
		"\u0000\u0000\u0259\u025c\u0001\u0000\u0000\u0000\u025a\u0258\u0001\u0000"+
		"\u0000\u0000\u025a\u025b\u0001\u0000\u0000\u0000\u025b\u025d\u0001\u0000"+
		"\u0000\u0000\u025c\u025a\u0001\u0000\u0000\u0000\u025d\u025e\u0005\u0005"+
		"\u0000\u0000\u025e\u0260\u0001\u0000\u0000\u0000\u025f\u0254\u0001\u0000"+
		"\u0000\u0000\u025f\u0260\u0001\u0000\u0000\u0000\u0260\u0262\u0001\u0000"+
		"\u0000\u0000\u0261\u0242\u0001\u0000\u0000\u0000\u0261\u0243\u0001\u0000"+
		"\u0000\u0000\u0261\u0244\u0001\u0000\u0000\u0000\u0261\u0253\u0001\u0000"+
		"\u0000\u0000\u0262K\u0001\u0000\u0000\u0000\u0263\u0268\u0003P(\u0000"+
		"\u0264\u0268\u0003R)\u0000\u0265\u0268\u0003T*\u0000\u0266\u0268\u0003"+
		"V+\u0000\u0267\u0263\u0001\u0000\u0000\u0000\u0267\u0264\u0001\u0000\u0000"+
		"\u0000\u0267\u0265\u0001\u0000\u0000\u0000\u0267\u0266\u0001\u0000\u0000"+
		"\u0000\u0268M\u0001\u0000\u0000\u0000\u0269\u026a\u0005J\u0000\u0000\u026a"+
		"\u026b\u0005\u0003\u0000\u0000\u026b\u026c\u0003\n\u0005\u0000\u026cO"+
		"\u0001\u0000\u0000\u0000\u026d\u026e\u0007\u0001\u0000\u0000\u026e\u026f"+
		"\u0005J\u0000\u0000\u026f\u0270\u0005\u0003\u0000\u0000\u0270\u0273\u0003"+
		"\n\u0005\u0000\u0271\u0272\u0005\u001e\u0000\u0000\u0272\u0274\u0003v"+
		";\u0000\u0273\u0271\u0001\u0000\u0000\u0000\u0273\u0274\u0001\u0000\u0000"+
		"\u0000\u0274Q\u0001\u0000\u0000\u0000\u0275\u0276\u00057\u0000\u0000\u0276"+
		"\u0277\u0007\u0002\u0000\u0000\u0277\u027a\u0003Z-\u0000\u0278\u0279\u0005"+
		"C\u0000\u0000\u0279\u027b\u0003Z-\u0000\u027a\u0278\u0001\u0000\u0000"+
		"\u0000\u027a\u027b\u0001\u0000\u0000\u0000\u027b\u027c\u0001\u0000\u0000"+
		"\u0000\u027c\u0280\u0005\b\u0000\u0000\u027d\u027f\u0003^/\u0000\u027e"+
		"\u027d\u0001\u0000\u0000\u0000\u027f\u0282\u0001\u0000\u0000\u0000\u0280"+
		"\u027e\u0001\u0000\u0000\u0000\u0280\u0281\u0001\u0000\u0000\u0000\u0281"+
		"\u0283\u0001\u0000\u0000\u0000\u0282\u0280\u0001\u0000\u0000\u0000\u0283"+
		"\u0284\u0005\t\u0000\u0000\u0284S\u0001\u0000\u0000\u0000\u0285\u0287"+
		"\u0007\u0003\u0000\u0000\u0286\u0285\u0001\u0000\u0000\u0000\u0286\u0287"+
		"\u0001\u0000\u0000\u0000\u0287\u0288\u0001\u0000\u0000\u0000\u0288\u0289"+
		"\u00058\u0000\u0000\u0289\u028a\u0005J\u0000\u0000\u028a\u028d\u0003Z"+
		"-\u0000\u028b\u028c\u0005C\u0000\u0000\u028c\u028e\u0003Z-\u0000\u028d"+
		"\u028b\u0001\u0000\u0000\u0000\u028d\u028e\u0001\u0000\u0000\u0000\u028e"+
		"\u028f\u0001\u0000\u0000\u0000\u028f\u0293\u0005\b\u0000\u0000\u0290\u0292"+
		"\u0003`0\u0000\u0291\u0290\u0001\u0000\u0000\u0000\u0292\u0295\u0001\u0000"+
		"\u0000\u0000\u0293\u0291\u0001\u0000\u0000\u0000\u0293\u0294\u0001\u0000"+
		"\u0000\u0000\u0294\u0296\u0001\u0000\u0000\u0000\u0295\u0293\u0001\u0000"+
		"\u0000\u0000\u0296\u0297\u0005\t\u0000\u0000\u0297U\u0001\u0000\u0000"+
		"\u0000\u0298\u029a\u0007\u0003\u0000\u0000\u0299\u0298\u0001\u0000\u0000"+
		"\u0000\u0299\u029a\u0001\u0000\u0000\u0000\u029a\u029b\u0001\u0000\u0000"+
		"\u0000\u029b\u029c\u0005B\u0000\u0000\u029c\u029d\u0005J\u0000\u0000\u029d"+
		"\u029e\u0003Z-\u0000\u029e\u02a2\u0005\b\u0000\u0000\u029f\u02a1\u0003"+
		"X,\u0000\u02a0\u029f\u0001\u0000\u0000\u0000\u02a1\u02a4\u0001\u0000\u0000"+
		"\u0000\u02a2\u02a0\u0001\u0000\u0000\u0000\u02a2\u02a3\u0001\u0000\u0000"+
		"\u0000\u02a3\u02a5\u0001\u0000\u0000\u0000\u02a4\u02a2\u0001\u0000\u0000"+
		"\u0000\u02a5\u02a6\u0005\t\u0000\u0000\u02a6W\u0001\u0000\u0000\u0000"+
		"\u02a7\u02aa\u0003d2\u0000\u02a8\u02aa\u0003p8\u0000\u02a9\u02a7\u0001"+
		"\u0000\u0000\u0000\u02a9\u02a8\u0001\u0000\u0000\u0000\u02aaY\u0001\u0000"+
		"\u0000\u0000\u02ab\u02ad\u0005\u0004\u0000\u0000\u02ac\u02ae\u0003\\."+
		"\u0000\u02ad\u02ac\u0001\u0000\u0000\u0000\u02ad\u02ae\u0001\u0000\u0000"+
		"\u0000\u02ae\u02b3\u0001\u0000\u0000\u0000\u02af\u02b0\u0005\u0001\u0000"+
		"\u0000\u02b0\u02b2\u0003\\.\u0000\u02b1\u02af\u0001\u0000\u0000\u0000"+
		"\u02b2\u02b5\u0001\u0000\u0000\u0000\u02b3\u02b1\u0001\u0000\u0000\u0000"+
		"\u02b3\u02b4\u0001\u0000\u0000\u0000\u02b4\u02b6\u0001\u0000\u0000\u0000"+
		"\u02b5\u02b3\u0001\u0000\u0000\u0000\u02b6\u02b7\u0005\u0005\u0000\u0000"+
		"\u02b7[\u0001\u0000\u0000\u0000\u02b8\u02b9\u0005J\u0000\u0000\u02b9\u02ba"+
		"\u0005\u0003\u0000\u0000\u02ba\u02bb\u0003\n\u0005\u0000\u02bb]\u0001"+
		"\u0000\u0000\u0000\u02bc\u02c2\u0003p8\u0000\u02bd\u02c2\u0003f3\u0000"+
		"\u02be\u02c2\u0003h4\u0000\u02bf\u02c2\u0003r9\u0000\u02c0\u02c2\u0003"+
		"b1\u0000\u02c1\u02bc\u0001\u0000\u0000\u0000\u02c1\u02bd\u0001\u0000\u0000"+
		"\u0000\u02c1\u02be\u0001\u0000\u0000\u0000\u02c1\u02bf\u0001\u0000\u0000"+
		"\u0000\u02c1\u02c0\u0001\u0000\u0000\u0000\u02c2_\u0001\u0000\u0000\u0000"+
		"\u02c3\u02ca\u0003d2\u0000\u02c4\u02ca\u0003p8\u0000\u02c5\u02ca\u0003"+
		"f3\u0000\u02c6\u02ca\u0003h4\u0000\u02c7\u02ca\u0003r9\u0000\u02c8\u02ca"+
		"\u0003b1\u0000\u02c9\u02c3\u0001\u0000\u0000\u0000\u02c9\u02c4\u0001\u0000"+
		"\u0000\u0000\u02c9\u02c5\u0001\u0000\u0000\u0000\u02c9\u02c6\u0001\u0000"+
		"\u0000\u0000\u02c9\u02c7\u0001\u0000\u0000\u0000\u02c9\u02c8\u0001\u0000"+
		"\u0000\u0000\u02caa\u0001\u0000\u0000\u0000\u02cb\u02cc\u0005#\u0000\u0000"+
		"\u02cc\u02cd\u0005J\u0000\u0000\u02cd\u02ce\u0005\u0003\u0000\u0000\u02ce"+
		"\u02cf\u0003\n\u0005\u0000\u02cf\u02d0\u0005\u001e\u0000\u0000\u02d0\u02d1"+
		"\u0003v;\u0000\u02d1c\u0001\u0000\u0000\u0000\u02d2\u02d3\u0005<\u0000"+
		"\u0000\u02d3\u02d4\u0005\u0003\u0000\u0000\u02d4\u02d5\u0003v;\u0000\u02d5"+
		"e\u0001\u0000\u0000\u0000\u02d6\u02d7\u0005=\u0000\u0000\u02d7\u02db\u0005"+
		"\u0003\u0000\u0000\u02d8\u02da\u0003l6\u0000\u02d9\u02d8\u0001\u0000\u0000"+
		"\u0000\u02da\u02dd\u0001\u0000\u0000\u0000\u02db\u02d9\u0001\u0000\u0000"+
		"\u0000\u02db\u02dc\u0001\u0000\u0000\u0000\u02dcg\u0001\u0000\u0000\u0000"+
		"\u02dd\u02db\u0001\u0000\u0000\u0000\u02de\u02df\u0005>\u0000\u0000\u02df"+
		"\u02e1\u0005\u0003\u0000\u0000\u02e0\u02e2\u0003j5\u0000\u02e1\u02e0\u0001"+
		"\u0000\u0000\u0000\u02e2\u02e3\u0001\u0000\u0000\u0000\u02e3\u02e1\u0001"+
		"\u0000\u0000\u0000\u02e3\u02e4\u0001\u0000\u0000\u0000\u02e4i\u0001\u0000"+
		"\u0000\u0000\u02e5\u02e6\u0003v;\u0000\u02e6\u02e7\u0005\'\u0000\u0000"+
		"\u02e7\u02e8\u0003v;\u0000\u02e8k\u0001\u0000\u0000\u0000\u02e9\u0302"+
		"\u0003n7\u0000\u02ea\u02eb\u0005!\u0000\u0000\u02eb\u02ec\u0005\u0004"+
		"\u0000\u0000\u02ec\u02ed\u0003v;\u0000\u02ed\u02ee\u0005\u0005\u0000\u0000"+
		"\u02ee\u02f2\u0005\b\u0000\u0000\u02ef\u02f1\u0003l6\u0000\u02f0\u02ef"+
		"\u0001\u0000\u0000\u0000\u02f1\u02f4\u0001\u0000\u0000\u0000\u02f2\u02f0"+
		"\u0001\u0000\u0000\u0000\u02f2\u02f3\u0001\u0000\u0000\u0000\u02f3\u02f5"+
		"\u0001\u0000\u0000\u0000\u02f4\u02f2\u0001\u0000\u0000\u0000\u02f5\u02ff"+
		"\u0005\t\u0000\u0000\u02f6\u02f7\u0005\"\u0000\u0000\u02f7\u02fb\u0005"+
		"\b\u0000\u0000\u02f8\u02fa\u0003l6\u0000\u02f9\u02f8\u0001\u0000\u0000"+
		"\u0000\u02fa\u02fd\u0001\u0000\u0000\u0000\u02fb\u02f9\u0001\u0000\u0000"+
		"\u0000\u02fb\u02fc\u0001\u0000\u0000\u0000\u02fc\u02fe\u0001\u0000\u0000"+
		"\u0000\u02fd\u02fb\u0001\u0000\u0000\u0000\u02fe\u0300\u0005\t\u0000\u0000"+
		"\u02ff\u02f6\u0001\u0000\u0000\u0000\u02ff\u0300\u0001\u0000\u0000\u0000"+
		"\u0300\u0302\u0001\u0000\u0000\u0000\u0301\u02e9\u0001\u0000\u0000\u0000"+
		"\u0301\u02ea\u0001\u0000\u0000\u0000\u0302m\u0001\u0000\u0000\u0000\u0303"+
		"\u0304\u0003\u0094J\u0000\u0304\u0305\u0005\u001e\u0000\u0000\u0305\u0306"+
		"\u0003v;\u0000\u0306\u031f\u0001\u0000\u0000\u0000\u0307\u0308\u0005E"+
		"\u0000\u0000\u0308\u0309\u0005\u0002\u0000\u0000\u0309\u030a\u0005J\u0000"+
		"\u0000\u030a\u030b\u0005\u0006\u0000\u0000\u030b\u030c\u0003v;\u0000\u030c"+
		"\u030d\u0005\u0007\u0000\u0000\u030d\u030e\u0005\u001e\u0000\u0000\u030e"+
		"\u030f\u0003v;\u0000\u030f\u031f\u0001\u0000\u0000\u0000\u0310\u0311\u0005"+
		"J\u0000\u0000\u0311\u0312\u0005\u0006\u0000\u0000\u0312\u0313\u0003v;"+
		"\u0000\u0313\u0314\u0005\u0007\u0000\u0000\u0314\u0315\u0005\u001e\u0000"+
		"\u0000\u0315\u0316\u0003v;\u0000\u0316\u031f\u0001\u0000\u0000\u0000\u0317"+
		"\u0318\u0005#\u0000\u0000\u0318\u0319\u0005J\u0000\u0000\u0319\u031a\u0005"+
		"\u0003\u0000\u0000\u031a\u031b\u0003\n\u0005\u0000\u031b\u031c\u0005\u001e"+
		"\u0000\u0000\u031c\u031d\u0003v;\u0000\u031d\u031f\u0001\u0000\u0000\u0000"+
		"\u031e\u0303\u0001\u0000\u0000\u0000\u031e\u0307\u0001\u0000\u0000\u0000"+
		"\u031e\u0310\u0001\u0000\u0000\u0000\u031e\u0317\u0001\u0000\u0000\u0000"+
		"\u031fo\u0001\u0000\u0000\u0000\u0320\u0321\u0005?\u0000\u0000\u0321\u0323"+
		"\u0005\u0003\u0000\u0000\u0322\u0324\u0003t:\u0000\u0323\u0322\u0001\u0000"+
		"\u0000\u0000\u0324\u0325\u0001\u0000\u0000\u0000\u0325\u0323\u0001\u0000"+
		"\u0000\u0000\u0325\u0326\u0001\u0000\u0000\u0000\u0326q\u0001\u0000\u0000"+
		"\u0000\u0327\u0328\u0005@\u0000\u0000\u0328\u032a\u0005\u0003\u0000\u0000"+
		"\u0329\u032b\u0003t:\u0000\u032a\u0329\u0001\u0000\u0000\u0000\u032b\u032c"+
		"\u0001\u0000\u0000\u0000\u032c\u032a\u0001\u0000\u0000\u0000\u032c\u032d"+
		"\u0001\u0000\u0000\u0000\u032ds\u0001\u0000\u0000\u0000\u032e\u0330\u0005"+
		"J\u0000\u0000\u032f\u0331\u0003\u0010\b\u0000\u0330\u032f\u0001\u0000"+
		"\u0000\u0000\u0330\u0331\u0001\u0000\u0000\u0000\u0331\u0332\u0001\u0000"+
		"\u0000\u0000\u0332\u033b\u0005\u0004\u0000\u0000\u0333\u0338\u0003v;\u0000"+
		"\u0334\u0335\u0005\u0001\u0000\u0000\u0335\u0337\u0003v;\u0000\u0336\u0334"+
		"\u0001\u0000\u0000\u0000\u0337\u033a\u0001\u0000\u0000\u0000\u0338\u0336"+
		"\u0001\u0000\u0000\u0000\u0338\u0339\u0001\u0000\u0000\u0000\u0339\u033c"+
		"\u0001\u0000\u0000\u0000\u033a\u0338\u0001\u0000\u0000\u0000\u033b\u0333"+
		"\u0001\u0000\u0000\u0000\u033b\u033c\u0001\u0000\u0000\u0000\u033c\u033d"+
		"\u0001\u0000\u0000\u0000\u033d\u033e\u0005\u0005\u0000\u0000\u033eu\u0001"+
		"\u0000\u0000\u0000\u033f\u0340\u0006;\uffff\uffff\u0000\u0340\u03a5\u0003"+
		"\u0082A\u0000\u0341\u0342\u0005\u0004\u0000\u0000\u0342\u0343\u0003v;"+
		"\u0000\u0343\u0344\u0005\u0005\u0000\u0000\u0344\u03a5\u0001\u0000\u0000"+
		"\u0000\u0345\u03a5\u0003\u0086C\u0000\u0346\u03a5\u0003\u0084B\u0000\u0347"+
		"\u03a5\u0003\u008aE\u0000\u0348\u03a5\u0003\u0094J\u0000\u0349\u03a5\u0003"+
		"\u0090H\u0000\u034a\u03a5\u0003\u0080@\u0000\u034b\u034c\u0005\u0011\u0000"+
		"\u0000\u034c\u03a5\u0003v;\u001b\u034d\u034e\u0005\r\u0000\u0000\u034e"+
		"\u03a5\u0003v;\u001a\u034f\u0350\u0005\u000f\u0000\u0000\u0350\u03a5\u0003"+
		"v;\u0019\u0351\u0352\u0005!\u0000\u0000\u0352\u0353\u0005\u0004\u0000"+
		"\u0000\u0353\u0354\u0003v;\u0000\u0354\u035a\u0005\u0005\u0000\u0000\u0355"+
		"\u0356\u0005\b\u0000\u0000\u0356\u0357\u0003v;\u0000\u0357\u0358\u0005"+
		"\t\u0000\u0000\u0358\u035b\u0001\u0000\u0000\u0000\u0359\u035b\u0003v"+
		";\u0000\u035a\u0355\u0001\u0000\u0000\u0000\u035a\u0359\u0001\u0000\u0000"+
		"\u0000\u035b\u035c\u0001\u0000\u0000\u0000\u035c\u0362\u0005\"\u0000\u0000"+
		"\u035d\u035e\u0005\b\u0000\u0000\u035e\u035f\u0003v;\u0000\u035f\u0360"+
		"\u0005\t\u0000\u0000\u0360\u0363\u0001\u0000\u0000\u0000\u0361\u0363\u0003"+
		"v;\u0000\u0362\u035d\u0001\u0000\u0000\u0000\u0362\u0361\u0001\u0000\u0000"+
		"\u0000\u0363\u03a5\u0001\u0000\u0000\u0000\u0364\u0365\u0005#\u0000\u0000"+
		"\u0365\u0366\u0005\u0004\u0000\u0000\u0366\u0367\u0005J\u0000\u0000\u0367"+
		"\u0368\u0005\u0003\u0000\u0000\u0368\u0369\u0003\n\u0005\u0000\u0369\u036a"+
		"\u0005\u001e\u0000\u0000\u036a\u036b\u0003v;\u0000\u036b\u0371\u0005\u0005"+
		"\u0000\u0000\u036c\u036d\u0005\b\u0000\u0000\u036d\u036e\u0003v;\u0000"+
		"\u036e\u036f\u0005\t\u0000\u0000\u036f\u0372\u0001\u0000\u0000\u0000\u0370"+
		"\u0372\u0003v;\u0000\u0371\u036c\u0001\u0000\u0000\u0000\u0371\u0370\u0001"+
		"\u0000\u0000\u0000\u0372\u03a5\u0001\u0000\u0000\u0000\u0373\u0374\u0005"+
		"$\u0000\u0000\u0374\u0375\u0005\u0004\u0000\u0000\u0375\u0376\u0003v;"+
		"\u0000\u0376\u0377\u0005\u0005\u0000\u0000\u0377\u0379\u0005\b\u0000\u0000"+
		"\u0378\u037a\u0003x<\u0000\u0379\u0378\u0001\u0000\u0000\u0000\u037a\u037b"+
		"\u0001\u0000\u0000\u0000\u037b\u0379\u0001\u0000\u0000\u0000\u037b\u037c"+
		"\u0001\u0000\u0000\u0000\u037c\u037d\u0001\u0000\u0000\u0000\u037d\u037e"+
		"\u0005\t\u0000\u0000\u037e\u03a5\u0001\u0000\u0000\u0000\u037f\u0380\u0005"+
		"$\u0000\u0000\u0380\u0382\u0005\b\u0000\u0000\u0381\u0383\u0003z=\u0000"+
		"\u0382\u0381\u0001\u0000\u0000\u0000\u0383\u0384\u0001\u0000\u0000\u0000"+
		"\u0384\u0382\u0001\u0000\u0000\u0000\u0384\u0385\u0001\u0000\u0000\u0000"+
		"\u0385\u0386\u0001\u0000\u0000\u0000\u0386\u0387\u0005\t\u0000\u0000\u0387"+
		"\u03a5\u0001\u0000\u0000\u0000\u0388\u0389\u00053\u0000\u0000\u0389\u038e"+
		"\u0005J\u0000\u0000\u038a\u038b\u0005\u0001\u0000\u0000\u038b\u038d\u0005"+
		"J\u0000\u0000\u038c\u038a\u0001\u0000\u0000\u0000\u038d\u0390\u0001\u0000"+
		"\u0000\u0000\u038e\u038c\u0001\u0000\u0000\u0000\u038e\u038f\u0001\u0000"+
		"\u0000\u0000\u038f\u0391\u0001\u0000\u0000\u0000\u0390\u038e\u0001\u0000"+
		"\u0000\u0000\u0391\u0392\u0005\u0003\u0000\u0000\u0392\u0393\u0003\n\u0005"+
		"\u0000\u0393\u0394\u0005\u0001\u0000\u0000\u0394\u0395\u0003v;\u0002\u0395"+
		"\u03a5\u0001\u0000\u0000\u0000\u0396\u0397\u00054\u0000\u0000\u0397\u039c"+
		"\u0005J\u0000\u0000\u0398\u0399\u0005\u0001\u0000\u0000\u0399\u039b\u0005"+
		"J\u0000\u0000\u039a\u0398\u0001\u0000\u0000\u0000\u039b\u039e\u0001\u0000"+
		"\u0000\u0000\u039c\u039a\u0001\u0000\u0000\u0000\u039c\u039d\u0001\u0000"+
		"\u0000\u0000\u039d\u039f\u0001\u0000\u0000\u0000\u039e\u039c\u0001\u0000"+
		"\u0000\u0000\u039f\u03a0\u0005\u0003\u0000\u0000\u03a0\u03a1\u0003\n\u0005"+
		"\u0000\u03a1\u03a2\u0005\u0001\u0000\u0000\u03a2\u03a3\u0003v;\u0001\u03a3"+
		"\u03a5\u0001\u0000\u0000\u0000\u03a4\u033f\u0001\u0000\u0000\u0000\u03a4"+
		"\u0341\u0001\u0000\u0000\u0000\u03a4\u0345\u0001\u0000\u0000\u0000\u03a4"+
		"\u0346\u0001\u0000\u0000\u0000\u03a4\u0347\u0001\u0000\u0000\u0000\u03a4"+
		"\u0348\u0001\u0000\u0000\u0000\u03a4\u0349\u0001\u0000\u0000\u0000\u03a4"+
		"\u034a\u0001\u0000\u0000\u0000\u03a4\u034b\u0001\u0000\u0000\u0000\u03a4"+
		"\u034d\u0001\u0000\u0000\u0000\u03a4\u034f\u0001\u0000\u0000\u0000\u03a4"+
		"\u0351\u0001\u0000\u0000\u0000\u03a4\u0364\u0001\u0000\u0000\u0000\u03a4"+
		"\u0373\u0001\u0000\u0000\u0000\u03a4\u037f\u0001\u0000\u0000\u0000\u03a4"+
		"\u0388\u0001\u0000\u0000\u0000\u03a4\u0396\u0001\u0000\u0000\u0000\u03a5"+
		"\u03de\u0001\u0000\u0000\u0000\u03a6\u03a7\n\u0018\u0000\u0000\u03a7\u03a8"+
		"\u0005\u0012\u0000\u0000\u03a8\u03dd\u0003v;\u0019\u03a9\u03aa\n\u0017"+
		"\u0000\u0000\u03aa\u03ab\u0005\u0013\u0000\u0000\u03ab\u03dd\u0003v;\u0018"+
		"\u03ac\u03ad\n\u0016\u0000\u0000\u03ad\u03ae\u0005\u0014\u0000\u0000\u03ae"+
		"\u03dd\u0003v;\u0017\u03af\u03b0\n\u0015\u0000\u0000\u03b0\u03b1\u0005"+
		"\u0015\u0000\u0000\u03b1\u03dd\u0003v;\u0016\u03b2\u03b3\n\u0014\u0000"+
		"\u0000\u03b3\u03b4\u0005\u0016\u0000\u0000\u03b4\u03dd\u0003v;\u0015\u03b5"+
		"\u03b6\n\u0013\u0000\u0000\u03b6\u03b7\u0005\u0017\u0000\u0000\u03b7\u03dd"+
		"\u0003v;\u0014\u03b8\u03b9\n\u0012\u0000\u0000\u03b9\u03ba\u0005\u0018"+
		"\u0000\u0000\u03ba\u03dd\u0003v;\u0013\u03bb\u03bc\n\u0011\u0000\u0000"+
		"\u03bc\u03bd\u0005\u0019\u0000\u0000\u03bd\u03dd\u0003v;\u0012\u03be\u03bf"+
		"\n\u0010\u0000\u0000\u03bf\u03c0\u0005\u001a\u0000\u0000\u03c0\u03dd\u0003"+
		"v;\u0011\u03c1\u03c2\n\u000f\u0000\u0000\u03c2\u03c3\u0005%\u0000\u0000"+
		"\u03c3\u03dd\u0003v;\u0010\u03c4\u03c5\n\u000e\u0000\u0000\u03c5\u03c6"+
		"\u0005\u001d\u0000\u0000\u03c6\u03dd\u0003v;\u000f\u03c7\u03c8\n\r\u0000"+
		"\u0000\u03c8\u03c9\u0005\u001b\u0000\u0000\u03c9\u03dd\u0003v;\u000e\u03ca"+
		"\u03cb\n\f\u0000\u0000\u03cb\u03cc\u0005\u001c\u0000\u0000\u03cc\u03dd"+
		"\u0003v;\r\u03cd\u03ce\n\u000b\u0000\u0000\u03ce\u03cf\u0005\r\u0000\u0000"+
		"\u03cf\u03dd\u0003v;\f\u03d0\u03d1\n\n\u0000\u0000\u03d1\u03d2\u0005\u000f"+
		"\u0000\u0000\u03d2\u03dd\u0003v;\u000b\u03d3\u03d4\n\t\u0000\u0000\u03d4"+
		"\u03d5\u0005\u001f\u0000\u0000\u03d5\u03dd\u0003v;\t\u03d6\u03d7\n\b\u0000"+
		"\u0000\u03d7\u03d8\u0005 \u0000\u0000\u03d8\u03dd\u0003v;\t\u03d9\u03da"+
		"\n\u0007\u0000\u0000\u03da\u03db\u0005&\u0000\u0000\u03db\u03dd\u0003"+
		"v;\b\u03dc\u03a6\u0001\u0000\u0000\u0000\u03dc\u03a9\u0001\u0000\u0000"+
		"\u0000\u03dc\u03ac\u0001\u0000\u0000\u0000\u03dc\u03af\u0001\u0000\u0000"+
		"\u0000\u03dc\u03b2\u0001\u0000\u0000\u0000\u03dc\u03b5\u0001\u0000\u0000"+
		"\u0000\u03dc\u03b8\u0001\u0000\u0000\u0000\u03dc\u03bb\u0001\u0000\u0000"+
		"\u0000\u03dc\u03be\u0001\u0000\u0000\u0000\u03dc\u03c1\u0001\u0000\u0000"+
		"\u0000\u03dc\u03c4\u0001\u0000\u0000\u0000\u03dc\u03c7\u0001\u0000\u0000"+
		"\u0000\u03dc\u03ca\u0001\u0000\u0000\u0000\u03dc\u03cd\u0001\u0000\u0000"+
		"\u0000\u03dc\u03d0\u0001\u0000\u0000\u0000\u03dc\u03d3\u0001\u0000\u0000"+
		"\u0000\u03dc\u03d6\u0001\u0000\u0000\u0000\u03dc\u03d9\u0001\u0000\u0000"+
		"\u0000\u03dd\u03e0\u0001\u0000\u0000\u0000\u03de\u03dc\u0001\u0000\u0000"+
		"\u0000\u03de\u03df\u0001\u0000\u0000\u0000\u03dfw\u0001\u0000\u0000\u0000"+
		"\u03e0\u03de\u0001\u0000\u0000\u0000\u03e1\u03e2\u0003|>\u0000\u03e2\u03e3"+
		"\u0005\'\u0000\u0000\u03e3\u03e4\u0003v;\u0000\u03e4\u03e9\u0001\u0000"+
		"\u0000\u0000\u03e5\u03e6\u0005\"\u0000\u0000\u03e6\u03e7\u0005\'\u0000"+
		"\u0000\u03e7\u03e9\u0003v;\u0000\u03e8\u03e1\u0001\u0000\u0000\u0000\u03e8"+
		"\u03e5\u0001\u0000\u0000\u0000\u03e9y\u0001\u0000\u0000\u0000\u03ea\u03eb"+
		"\u0003v;\u0000\u03eb\u03ec\u0005\'\u0000\u0000\u03ec\u03ed\u0003v;\u0000"+
		"\u03ed\u03f2\u0001\u0000\u0000\u0000\u03ee\u03ef\u0005\"\u0000\u0000\u03ef"+
		"\u03f0\u0005\'\u0000\u0000\u03f0\u03f2\u0003v;\u0000\u03f1\u03ea\u0001"+
		"\u0000\u0000\u0000\u03f1\u03ee\u0001\u0000\u0000\u0000\u03f2{\u0001\u0000"+
		"\u0000\u0000\u03f3\u03f6\u0003\u0082A\u0000\u03f4\u03f6\u0003\u0090H\u0000"+
		"\u03f5\u03f3\u0001\u0000\u0000\u0000\u03f5\u03f4\u0001\u0000\u0000\u0000"+
		"\u03f6}\u0001\u0000\u0000\u0000\u03f7\u03f8\u0006?\uffff\uffff\u0000\u03f8"+
		"\u03ff\u0003\u0004\u0002\u0000\u03f9\u03ff\u0005J\u0000\u0000\u03fa\u03fb"+
		"\u0005\u0004\u0000\u0000\u03fb\u03fc\u0003~?\u0000\u03fc\u03fd\u0005\u0005"+
		"\u0000\u0000\u03fd\u03ff\u0001\u0000\u0000\u0000\u03fe\u03f7\u0001\u0000"+
		"\u0000\u0000\u03fe\u03f9\u0001\u0000\u0000\u0000\u03fe\u03fa\u0001\u0000"+
		"\u0000\u0000\u03ff\u0405\u0001\u0000\u0000\u0000\u0400\u0401\n\u0001\u0000"+
		"\u0000\u0401\u0402\u0005\n\u0000\u0000\u0402\u0404\u0003~?\u0002\u0403"+
		"\u0400\u0001\u0000\u0000\u0000\u0404\u0407\u0001\u0000\u0000\u0000\u0405"+
		"\u0403\u0001\u0000\u0000\u0000\u0405\u0406\u0001\u0000\u0000\u0000\u0406"+
		"\u007f\u0001\u0000\u0000\u0000\u0407\u0405\u0001\u0000\u0000\u0000\u0408"+
		"\u0409\u0005J\u0000\u0000\u0409\u040a\u0005\u0002\u0000\u0000\u040a\u040b"+
		"\u0005J\u0000\u0000\u040b\u040c\u0005\u0010\u0000\u0000\u040c\u040d\u0005"+
		"J\u0000\u0000\u040d\u040e\u0005\u0002\u0000\u0000\u040e\u040f\u0005J\u0000"+
		"\u0000\u040f\u0081\u0001\u0000\u0000\u0000\u0410\u0411\u0007\u0004\u0000"+
		"\u0000\u0411\u0083\u0001\u0000\u0000\u0000\u0412\u0419\u0006B\uffff\uffff"+
		"\u0000\u0413\u041a\u0003\u008aE\u0000\u0414\u041a\u0003\u0094J\u0000\u0415"+
		"\u0416\u0005\u0004\u0000\u0000\u0416\u0417\u0003v;\u0000\u0417\u0418\u0005"+
		"\u0005\u0000\u0000\u0418\u041a\u0001\u0000\u0000\u0000\u0419\u0413\u0001"+
		"\u0000\u0000\u0000\u0419\u0414\u0001\u0000\u0000\u0000\u0419\u0415\u0001"+
		"\u0000\u0000\u0000\u041a\u041b\u0001\u0000\u0000\u0000\u041b\u041c\u0005"+
		"\u0006\u0000\u0000\u041c\u041d\u0003v;\u0000\u041d\u041e\u0005\u0007\u0000"+
		"\u0000\u041e\u0441\u0001\u0000\u0000\u0000\u041f\u0426\u0003\u008aE\u0000"+
		"\u0420\u0426\u0003\u0094J\u0000\u0421\u0422\u0005\u0004\u0000\u0000\u0422"+
		"\u0423\u0003v;\u0000\u0423\u0424\u0005\u0005\u0000\u0000\u0424\u0426\u0001"+
		"\u0000\u0000\u0000\u0425\u041f\u0001\u0000\u0000\u0000\u0425\u0420\u0001"+
		"\u0000\u0000\u0000\u0425\u0421\u0001\u0000\u0000\u0000\u0426\u0427\u0001"+
		"\u0000\u0000\u0000\u0427\u0428\u0005\u0002\u0000\u0000\u0428\u0429\u0005"+
		"J\u0000\u0000\u0429\u0432\u0005\u0004\u0000\u0000\u042a\u042f\u0003\u008c"+
		"F\u0000\u042b\u042c\u0005\u0001\u0000\u0000\u042c\u042e\u0003\u008cF\u0000"+
		"\u042d\u042b\u0001\u0000\u0000\u0000\u042e\u0431\u0001\u0000\u0000\u0000"+
		"\u042f\u042d\u0001\u0000\u0000\u0000\u042f\u0430\u0001\u0000\u0000\u0000"+
		"\u0430\u0433\u0001\u0000\u0000\u0000\u0431\u042f\u0001\u0000\u0000\u0000"+
		"\u0432\u042a\u0001\u0000\u0000\u0000\u0432\u0433\u0001\u0000\u0000\u0000"+
		"\u0433\u0434\u0001\u0000\u0000\u0000\u0434\u0435\u0005\u0005\u0000\u0000"+
		"\u0435\u0441\u0001\u0000\u0000\u0000\u0436\u043c\u0003\u008aE\u0000\u0437"+
		"\u0438\u0005\u0004\u0000\u0000\u0438\u0439\u0003v;\u0000\u0439\u043a\u0005"+
		"\u0005\u0000\u0000\u043a\u043c\u0001\u0000\u0000\u0000\u043b\u0436\u0001"+
		"\u0000\u0000\u0000\u043b\u0437\u0001\u0000\u0000\u0000\u043c\u043d\u0001"+
		"\u0000\u0000\u0000\u043d\u043e\u0005\u0002\u0000\u0000\u043e\u043f\u0005"+
		"J\u0000\u0000\u043f\u0441\u0001\u0000\u0000\u0000\u0440\u0412\u0001\u0000"+
		"\u0000\u0000\u0440\u0425\u0001\u0000\u0000\u0000\u0440\u043b\u0001\u0000"+
		"\u0000\u0000\u0441\u045b\u0001\u0000\u0000\u0000\u0442\u0443\n\u0006\u0000"+
		"\u0000\u0443\u0444\u0005\u0006\u0000\u0000\u0444\u0445\u0003v;\u0000\u0445"+
		"\u0446\u0005\u0007\u0000\u0000\u0446\u045a\u0001\u0000\u0000\u0000\u0447"+
		"\u0448\n\u0005\u0000\u0000\u0448\u0449\u0005\u0002\u0000\u0000\u0449\u044a"+
		"\u0005J\u0000\u0000\u044a\u0453\u0005\u0004\u0000\u0000\u044b\u0450\u0003"+
		"\u008cF\u0000\u044c\u044d\u0005\u0001\u0000\u0000\u044d\u044f\u0003\u008c"+
		"F\u0000\u044e\u044c\u0001\u0000\u0000\u0000\u044f\u0452\u0001\u0000\u0000"+
		"\u0000\u0450\u044e\u0001\u0000\u0000\u0000\u0450\u0451\u0001\u0000\u0000"+
		"\u0000\u0451\u0454\u0001\u0000\u0000\u0000\u0452\u0450\u0001\u0000\u0000"+
		"\u0000\u0453\u044b\u0001\u0000\u0000\u0000\u0453\u0454\u0001\u0000\u0000"+
		"\u0000\u0454\u0455\u0001\u0000\u0000\u0000\u0455\u045a\u0005\u0005\u0000"+
		"\u0000\u0456\u0457\n\u0004\u0000\u0000\u0457\u0458\u0005\u0002\u0000\u0000"+
		"\u0458\u045a\u0005J\u0000\u0000\u0459\u0442\u0001\u0000\u0000\u0000\u0459"+
		"\u0447\u0001\u0000\u0000\u0000\u0459\u0456\u0001\u0000\u0000\u0000\u045a"+
		"\u045d\u0001\u0000\u0000\u0000\u045b\u0459\u0001\u0000\u0000\u0000\u045b"+
		"\u045c\u0001\u0000\u0000\u0000\u045c\u0085\u0001\u0000\u0000\u0000\u045d"+
		"\u045b\u0001\u0000\u0000\u0000\u045e\u0463\u0003\u0088D\u0000\u045f\u0460"+
		"\u0005\u0002\u0000\u0000\u0460\u0462\u0005J\u0000\u0000\u0461\u045f\u0001"+
		"\u0000\u0000\u0000\u0462\u0465\u0001\u0000\u0000\u0000\u0463\u0461\u0001"+
		"\u0000\u0000\u0000\u0463\u0464\u0001\u0000\u0000\u0000\u0464\u0087\u0001"+
		"\u0000\u0000\u0000\u0465\u0463\u0001\u0000\u0000\u0000\u0466\u0469\u0005"+
		"E\u0000\u0000\u0467\u0468\u0005\u0002\u0000\u0000\u0468\u046a\u0005J\u0000"+
		"\u0000\u0469\u0467\u0001\u0000\u0000\u0000\u046a\u046b\u0001\u0000\u0000"+
		"\u0000\u046b\u0469\u0001\u0000\u0000\u0000\u046b\u046c\u0001\u0000\u0000"+
		"\u0000\u046c\u046d\u0001\u0000\u0000\u0000\u046d\u0476\u0005\u0004\u0000"+
		"\u0000\u046e\u0473\u0003\u008cF\u0000\u046f\u0470\u0005\u0001\u0000\u0000"+
		"\u0470\u0472\u0003\u008cF\u0000\u0471\u046f\u0001\u0000\u0000\u0000\u0472"+
		"\u0475\u0001\u0000\u0000\u0000\u0473\u0471\u0001\u0000\u0000\u0000\u0473"+
		"\u0474\u0001\u0000\u0000\u0000\u0474\u0477\u0001\u0000\u0000\u0000\u0475"+
		"\u0473\u0001\u0000\u0000\u0000\u0476\u046e\u0001\u0000\u0000\u0000\u0476"+
		"\u0477\u0001\u0000\u0000\u0000\u0477\u0478\u0001\u0000\u0000\u0000\u0478"+
		"\u048d\u0005\u0005\u0000\u0000\u0479\u047c\u0005J\u0000\u0000\u047a\u047b"+
		"\u0005\u0002\u0000\u0000\u047b\u047d\u0005J\u0000\u0000\u047c\u047a\u0001"+
		"\u0000\u0000\u0000\u047d\u047e\u0001\u0000\u0000\u0000\u047e\u047c\u0001"+
		"\u0000\u0000\u0000\u047e\u047f\u0001\u0000\u0000\u0000\u047f\u0480\u0001"+
		"\u0000\u0000\u0000\u0480\u0489\u0005\u0004\u0000\u0000\u0481\u0486\u0003"+
		"\u008cF\u0000\u0482\u0483\u0005\u0001\u0000\u0000\u0483\u0485\u0003\u008c"+
		"F\u0000\u0484\u0482\u0001\u0000\u0000\u0000\u0485\u0488\u0001\u0000\u0000"+
		"\u0000\u0486\u0484\u0001\u0000\u0000\u0000\u0486\u0487\u0001\u0000\u0000"+
		"\u0000\u0487\u048a\u0001\u0000\u0000\u0000\u0488\u0486\u0001\u0000\u0000"+
		"\u0000\u0489\u0481\u0001\u0000\u0000\u0000\u0489\u048a\u0001\u0000\u0000"+
		"\u0000\u048a\u048b\u0001\u0000\u0000\u0000\u048b\u048d\u0005\u0005\u0000"+
		"\u0000\u048c\u0466\u0001\u0000\u0000\u0000\u048c\u0479\u0001\u0000\u0000"+
		"\u0000\u048d\u0089\u0001\u0000\u0000\u0000\u048e\u0490\u0005J\u0000\u0000"+
		"\u048f\u0491\u0003\u0010\b\u0000\u0490\u048f\u0001\u0000\u0000\u0000\u0490"+
		"\u0491\u0001\u0000\u0000\u0000\u0491\u0492\u0001\u0000\u0000\u0000\u0492"+
		"\u049b\u0005\u0004\u0000\u0000\u0493\u0498\u0003\u008cF\u0000\u0494\u0495"+
		"\u0005\u0001\u0000\u0000\u0495\u0497\u0003\u008cF\u0000\u0496\u0494\u0001"+
		"\u0000\u0000\u0000\u0497\u049a\u0001\u0000\u0000\u0000\u0498\u0496\u0001"+
		"\u0000\u0000\u0000\u0498\u0499\u0001\u0000\u0000\u0000\u0499\u049c\u0001"+
		"\u0000\u0000\u0000\u049a\u0498\u0001\u0000\u0000\u0000\u049b\u0493\u0001"+
		"\u0000\u0000\u0000\u049b\u049c\u0001\u0000\u0000\u0000\u049c\u049d\u0001"+
		"\u0000\u0000\u0000\u049d\u049e\u0005\u0005\u0000\u0000\u049e\u008b\u0001"+
		"\u0000\u0000\u0000\u049f\u04a2\u0003\u008eG\u0000\u04a0\u04a2\u0003v;"+
		"\u0000\u04a1\u049f\u0001\u0000\u0000\u0000\u04a1\u04a0\u0001\u0000\u0000"+
		"\u0000\u04a2\u008d\u0001\u0000\u0000\u0000\u04a3\u04a4\u0005J\u0000\u0000"+
		"\u04a4\u04a5\u0005\'\u0000\u0000\u04a5\u04ae\u0003v;\u0000\u04a6\u04a7"+
		"\u0005\u0004\u0000\u0000\u04a7\u04a8\u0005J\u0000\u0000\u04a8\u04a9\u0005"+
		"\u0001\u0000\u0000\u04a9\u04aa\u0005J\u0000\u0000\u04aa\u04ab\u0005\u0005"+
		"\u0000\u0000\u04ab\u04ac\u0005\'\u0000\u0000\u04ac\u04ae\u0003v;\u0000"+
		"\u04ad\u04a3\u0001\u0000\u0000\u0000\u04ad\u04a6\u0001\u0000\u0000\u0000"+
		"\u04ae\u008f\u0001\u0000\u0000\u0000\u04af\u04b0\u0003\n\u0005\u0000\u04b0"+
		"\u04b1\u0005\b\u0000\u0000\u04b1\u04b6\u0003\u0092I\u0000\u04b2\u04b3"+
		"\u0005\u0001\u0000\u0000\u04b3\u04b5\u0003\u0092I\u0000\u04b4\u04b2\u0001"+
		"\u0000\u0000\u0000\u04b5\u04b8\u0001\u0000\u0000\u0000\u04b6\u04b4\u0001"+
		"\u0000\u0000\u0000\u04b6\u04b7\u0001\u0000\u0000\u0000\u04b7\u04b9\u0001"+
		"\u0000\u0000\u0000\u04b8\u04b6\u0001\u0000\u0000\u0000\u04b9\u04ba\u0005"+
		"\t\u0000\u0000\u04ba\u0091\u0001\u0000\u0000\u0000\u04bb\u04bc\u0005J"+
		"\u0000\u0000\u04bc\u04bd\u0005\u001e\u0000\u0000\u04bd\u04be\u0003v;\u0000"+
		"\u04be\u0093\u0001\u0000\u0000\u0000\u04bf\u04c0\u0005E\u0000\u0000\u04c0"+
		"\u04c1\u0005\u0002\u0000\u0000\u04c1\u04c6\u0005J\u0000\u0000\u04c2\u04c3"+
		"\u0005\u0002\u0000\u0000\u04c3\u04c5\u0005J\u0000\u0000\u04c4\u04c2\u0001"+
		"\u0000\u0000\u0000\u04c5\u04c8\u0001\u0000\u0000\u0000\u04c6\u04c4\u0001"+
		"\u0000\u0000\u0000\u04c6\u04c7\u0001\u0000\u0000\u0000\u04c7\u04d2\u0001"+
		"\u0000\u0000\u0000\u04c8\u04c6\u0001\u0000\u0000\u0000\u04c9\u04ce\u0005"+
		"J\u0000\u0000\u04ca\u04cb\u0005\u0002\u0000\u0000\u04cb\u04cd\u0005J\u0000"+
		"\u0000\u04cc\u04ca\u0001\u0000\u0000\u0000\u04cd\u04d0\u0001\u0000\u0000"+
		"\u0000\u04ce\u04cc\u0001\u0000\u0000\u0000\u04ce\u04cf\u0001\u0000\u0000"+
		"\u0000\u04cf\u04d2\u0001\u0000\u0000\u0000\u04d0\u04ce\u0001\u0000\u0000"+
		"\u0000\u04d1\u04bf\u0001\u0000\u0000\u0000\u04d1\u04c9\u0001\u0000\u0000"+
		"\u0000\u04d2\u0095\u0001\u0000\u0000\u0000\u0083\u0098\u009a\u00a7\u00ac"+
		"\u00b0\u00b5\u00b9\u00bd\u00c1\u00c4\u00ce\u00d3\u00d7\u00dd\u00e5\u00f0"+
		"\u00f8\u0101\u0109\u0111\u0116\u011c\u0126\u0130\u013f\u0143\u014d\u0153"+
		"\u0161\u0165\u016f\u0173\u017f\u0183\u018d\u0191\u0193\u0197\u019f\u01a5"+
		"\u01b2\u01b8\u01be\u01c3\u01ca\u01e1\u01e5\u01ed\u01f2\u01fd\u0201\u020b"+
		"\u0211\u021b\u022b\u0233\u023b\u023e\u024c\u0251\u025a\u025f\u0261\u0267"+
		"\u0273\u027a\u0280\u0286\u028d\u0293\u0299\u02a2\u02a9\u02ad\u02b3\u02c1"+
		"\u02c9\u02db\u02e3\u02f2\u02fb\u02ff\u0301\u031e\u0325\u032c\u0330\u0338"+
		"\u033b\u035a\u0362\u0371\u037b\u0384\u038e\u039c\u03a4\u03dc\u03de\u03e8"+
		"\u03f1\u03f5\u03fe\u0405\u0419\u0425\u042f\u0432\u043b\u0440\u0450\u0453"+
		"\u0459\u045b\u0463\u046b\u0473\u0476\u047e\u0486\u0489\u048c\u0490\u0498"+
		"\u049b\u04a1\u04ad\u04b6\u04c6\u04ce\u04d1";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}