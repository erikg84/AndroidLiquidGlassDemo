// Bottom sheet examples for Wrenchworks home (v2)
// Four patterns: product detail, filters, store pickup, add-to-cart confirmation.

function WWPhone({ children, width = 390, height = 844 }) {
  return (
    <div style={{
      width, height, borderRadius: 54, position: 'relative', overflow: 'hidden',
      background: '#000',
      boxShadow: '0 0 0 11px #1a1613, 0 0 0 13px #3a2f28, 0 40px 80px rgba(0,0,0,0.3)',
    }}>
      <div style={{
        position: 'absolute', top: 11, left: '50%', transform: 'translateX(-50%)',
        width: 124, height: 36, borderRadius: 20, background: '#000', zIndex: 300,
      }} />
      <div style={{
        position: 'absolute', bottom: 8, left: '50%', transform: 'translateX(-50%)',
        width: 134, height: 5, borderRadius: 3, background: 'rgba(255,247,237,0.4)', zIndex: 300,
      }} />
      {children}
    </div>
  );
}

// Dimmed underlay — static snapshot of the home screen
function WWUnderlay({ dim = true }) {
  return (
    <div style={{ position: 'absolute', inset: 0 }}>
      <div style={{ transform: 'scale(1)', transformOrigin: 'top left', pointerEvents: 'none' }}>
        <WrenchworksHomeV2 />
      </div>
      {dim && (
        <div style={{
          position: 'absolute', inset: 0, zIndex: 100,
          background: 'rgba(20,14,10,0.4)',
          backdropFilter: 'blur(2px) saturate(0.8)',
          WebkitBackdropFilter: 'blur(2px) saturate(0.8)',
        }} />
      )}
    </div>
  );
}

function Grabber() {
  return (
    <div style={{
      width: 38, height: 5, borderRadius: 3,
      background: 'rgba(30,22,16,0.2)',
      margin: '0 auto 14px',
    }} />
  );
}

// ── 1. Product detail sheet (medium detent) ──────────────────
function Sheet_WWProduct() {
  return (
    <WWPhone>
      <WWUnderlay />
      <div style={{
        position: 'absolute', left: 10, right: 10, bottom: 10, top: 280, zIndex: 200,
      }}>
        <LiquidGlass dark={false} radius={32} intensity={1.4}>
          <div style={{ padding: '12px 20px 22px', color: WW.ink, height: '100%' }}>
            <Grabber />
            <div style={{ display: 'flex', gap: 14, marginBottom: 14 }}>
              <ProductArt kind="chair" style={{ width: 96, aspectRatio: '1/1', borderRadius: 12, flexShrink: 0 }} />
              <div style={{ flex: 1, minWidth: 0 }}>
                <div style={{
                  fontFamily: MONO, fontSize: 9, letterSpacing: 1, color: WW.primary,
                  textTransform: 'uppercase', fontWeight: 700, marginBottom: 4,
                }}>Furniture · Lounge</div>
                <div style={{
                  fontFamily: SERIF, fontSize: 22, fontWeight: 700, color: WW.ink,
                  lineHeight: 1, letterSpacing: -0.2,
                }}>Walnut Lounge Chair</div>
                <div style={{ display: 'flex', alignItems: 'baseline', gap: 8, marginTop: 8 }}>
                  <div style={{ fontFamily: SERIF, fontSize: 22, fontWeight: 800, color: WW.primary, lineHeight: 1 }}>$489</div>
                  <div style={{ fontFamily: SANS, fontSize: 13, color: WW.muted, textDecoration: 'line-through' }}>$649</div>
                  <div style={{
                    padding: '2px 7px', borderRadius: 4, background: WW.primary, color: '#fff',
                    fontFamily: MONO, fontSize: 9, fontWeight: 700, letterSpacing: 0.5,
                  }}>—25%</div>
                </div>
                <div style={{
                  display: 'flex', alignItems: 'center', gap: 4, marginTop: 8,
                  fontFamily: MONO, fontSize: 11, color: WW.muted,
                }}>
                  <WWIcon name="star" size={12} color={WW.gold} sw={2} />
                  <span style={{ color: WW.ink, fontWeight: 700 }}>4.5</span>
                  <span>(312 reviews)</span>
                </div>
              </div>
            </div>

            {/* Color swatches */}
            <div style={{ marginBottom: 14 }}>
              <div style={{
                fontFamily: MONO, fontSize: 9, letterSpacing: 0.8, color: WW.muted,
                textTransform: 'uppercase', marginBottom: 8, fontWeight: 700,
              }}>Finish · Walnut</div>
              <div style={{ display: 'flex', gap: 8 }}>
                {[
                  { c: '#5a3d20', a: true, label: 'Walnut' },
                  { c: '#2a1a0e', label: 'Ebony' },
                  { c: '#c9a878', label: 'Oak' },
                  { c: '#e8e0d4', label: 'Ash' },
                ].map((sw, i) => (
                  <div key={i} style={{
                    width: 36, height: 36, borderRadius: 18,
                    background: sw.c,
                    border: sw.a ? `2px solid ${WW.primary}` : '2px solid transparent',
                    outline: sw.a ? `1px solid ${WW.primary}` : 'none',
                    outlineOffset: 2,
                    boxShadow: 'inset 0 0 0 1px rgba(0,0,0,0.08)',
                  }} />
                ))}
              </div>
            </div>

            {/* Delivery strip */}
            <div style={{
              display: 'flex', alignItems: 'center', gap: 10, padding: '12px 14px',
              borderRadius: 12, background: 'rgba(61,107,63,0.1)',
              border: '1px solid rgba(61,107,63,0.2)', marginBottom: 14,
            }}>
              <WWIcon name="truck" size={20} color={WW.sale} />
              <div style={{ flex: 1 }}>
                <div style={{ fontFamily: SANS, fontSize: 13, fontWeight: 700, color: WW.ink }}>
                  Free delivery by Apr 28
                </div>
                <div style={{ fontFamily: MONO, fontSize: 10, color: WW.muted, marginTop: 2 }}>
                  Or pick up today · North Irving
                </div>
              </div>
            </div>

            {/* CTAs */}
            <div style={{ display: 'flex', gap: 8 }}>
              <button style={{
                flex: 1, padding: '13px', borderRadius: 14, border: `1.5px solid ${WW.ink}`,
                background: 'transparent', color: WW.ink, cursor: 'pointer',
                fontFamily: SANS, fontSize: 14, fontWeight: 700,
              }}>Save</button>
              <button style={{
                flex: 2, padding: '13px', borderRadius: 14, border: 'none',
                background: WW.primary, color: '#fff', cursor: 'pointer',
                fontFamily: SANS, fontSize: 14, fontWeight: 700,
                boxShadow: `0 6px 16px ${WW.primaryGlow}`,
              }}>Add to cart · $489</button>
            </div>
          </div>
        </LiquidGlass>
      </div>
    </WWPhone>
  );
}

// ── 2. Filters sheet (large detent) ─────────────────────────
function Sheet_WWFilters() {
  return (
    <WWPhone>
      <WWUnderlay />
      <div style={{
        position: 'absolute', left: 10, right: 10, bottom: 10, top: 90, zIndex: 200,
      }}>
        <LiquidGlass dark={false} radius={32} intensity={1.4}>
          <div style={{ padding: '12px 20px 22px', color: WW.ink }}>
            <Grabber />
            <div style={{
              display: 'flex', alignItems: 'center', justifyContent: 'space-between', marginBottom: 18,
            }}>
              <div>
                <div style={{
                  fontFamily: MONO, fontSize: 9, letterSpacing: 1, color: WW.muted,
                  textTransform: 'uppercase', fontWeight: 700, marginBottom: 3,
                }}>Refine · 1,284 results</div>
                <div style={{ fontFamily: SERIF, fontSize: 26, fontWeight: 700, letterSpacing: -0.3 }}>
                  Filters
                </div>
              </div>
              <div style={{
                fontFamily: SANS, fontSize: 13, fontWeight: 600, color: WW.primary,
              }}>Reset</div>
            </div>

            {/* Category chips */}
            <FilterGroup label="Category">
              {['All', 'Power tools', 'Hand tools', 'Furniture', 'Paint', 'Lighting'].map((c, i) => (
                <Chip key={c} active={i === 3} label={c} />
              ))}
            </FilterGroup>

            {/* Price range */}
            <FilterGroup label="Price · $120 – $890">
              <div style={{ padding: '4px 4px 0' }}>
                <div style={{ position: 'relative', height: 4, background: 'rgba(30,20,15,0.1)', borderRadius: 2 }}>
                  <div style={{ position: 'absolute', left: '12%', right: '22%', top: 0, bottom: 0, background: WW.primary, borderRadius: 2 }} />
                  <div style={{ position: 'absolute', left: '12%', top: -8, width: 20, height: 20, borderRadius: 10, background: '#fff', boxShadow: '0 2px 6px rgba(0,0,0,0.2)', transform: 'translateX(-50%)' }} />
                  <div style={{ position: 'absolute', left: '78%', top: -8, width: 20, height: 20, borderRadius: 10, background: '#fff', boxShadow: '0 2px 6px rgba(0,0,0,0.2)', transform: 'translateX(-50%)' }} />
                </div>
              </div>
            </FilterGroup>

            {/* Brand */}
            <FilterGroup label="Brand">
              {['RigidWorks', 'Nordlund', 'OakRow', 'Meridian', 'Forgecraft'].map((b, i) => (
                <Chip key={b} active={i === 1 || i === 2} label={b} />
              ))}
            </FilterGroup>

            {/* Availability */}
            <FilterGroup label="Get it">
              {['Any', 'Ship free', 'Pickup today', 'In stock near me'].map((b, i) => (
                <Chip key={b} active={i === 2} label={b} icon={i === 2 ? 'truck' : null} />
              ))}
            </FilterGroup>

            {/* Rating */}
            <FilterGroup label="Rating">
              {[4.5, 4.0, 3.5].map((r, i) => (
                <Chip key={r} active={i === 0} label={`${r}★ & up`} />
              ))}
            </FilterGroup>

            {/* Apply */}
            <button style={{
              width: '100%', marginTop: 8, padding: '14px', borderRadius: 14, border: 'none',
              background: WW.primary, color: '#fff', cursor: 'pointer',
              fontFamily: SANS, fontSize: 14, fontWeight: 700,
              boxShadow: `0 6px 16px ${WW.primaryGlow}`,
            }}>Show 284 results</button>
          </div>
        </LiquidGlass>
      </div>
    </WWPhone>
  );
}

function FilterGroup({ label, children }) {
  return (
    <div style={{ marginBottom: 18 }}>
      <div style={{
        fontFamily: MONO, fontSize: 9, letterSpacing: 1, color: WW.muted,
        textTransform: 'uppercase', fontWeight: 700, marginBottom: 10,
      }}>{label}</div>
      <div style={{ display: 'flex', flexWrap: 'wrap', gap: 6 }}>{children}</div>
    </div>
  );
}

function Chip({ label, active, icon }) {
  return (
    <div style={{
      display: 'inline-flex', alignItems: 'center', gap: 5,
      padding: '7px 12px', borderRadius: 18,
      background: active ? WW.primary : 'rgba(30,20,15,0.05)',
      color: active ? '#fff' : WW.ink,
      border: active ? 'none' : '1px solid rgba(30,20,15,0.08)',
      fontFamily: SANS, fontSize: 12, fontWeight: active ? 700 : 500,
      whiteSpace: 'nowrap',
    }}>
      {icon && <WWIcon name={icon} size={12} color={active ? '#fff' : WW.inkSoft} />}
      {label}
    </div>
  );
}

// ── 3. Store pickup sheet (small detent, nav visible) ────────
function Sheet_WWStore() {
  return (
    <WWPhone>
      <WWUnderlay dim={false} />
      <div style={{
        position: 'absolute', left: 10, right: 10, bottom: 100, zIndex: 200,
      }}>
        <LiquidGlass dark={false} radius={28} intensity={1.3}>
          <div style={{ padding: '12px 18px 18px' }}>
            <Grabber />
            <div style={{
              fontFamily: MONO, fontSize: 9, letterSpacing: 1, color: WW.muted,
              textTransform: 'uppercase', fontWeight: 700, marginBottom: 4,
            }}>Pickup · 3 stores nearby</div>
            <div style={{ fontFamily: SERIF, fontSize: 20, fontWeight: 700, color: WW.ink, marginBottom: 14, letterSpacing: -0.2 }}>
              Ready in as fast as 20 min
            </div>

            {[
              { name: 'North Irving', dist: '2.3 mi', stock: 'In stock · 6', status: 'active', time: 'Ready today' },
              { name: 'Plano West', dist: '5.8 mi', stock: 'In stock · 12', status: null, time: 'Ready today' },
              { name: 'Lewisville', dist: '9.1 mi', stock: 'Low stock · 2', status: 'low', time: 'Ready tomorrow' },
            ].map((s, i) => (
              <div key={i} style={{
                display: 'flex', alignItems: 'center', gap: 12,
                padding: '12px 14px', borderRadius: 14, marginBottom: 6,
                background: s.status === 'active' ? 'rgba(184,55,31,0.08)' : 'rgba(30,20,15,0.03)',
                border: s.status === 'active' ? `1.5px solid ${WW.primary}` : '1px solid rgba(30,20,15,0.06)',
              }}>
                <div style={{
                  width: 36, height: 36, borderRadius: 10,
                  background: s.status === 'active' ? WW.primary : 'rgba(30,20,15,0.08)',
                  color: s.status === 'active' ? '#fff' : WW.inkSoft,
                  display: 'flex', alignItems: 'center', justifyContent: 'center',
                }}>
                  <WWIcon name="store" size={18} />
                </div>
                <div style={{ flex: 1 }}>
                  <div style={{
                    fontFamily: SANS, fontSize: 14, fontWeight: 700, color: WW.ink, lineHeight: 1.1,
                  }}>{s.name}</div>
                  <div style={{
                    display: 'flex', alignItems: 'center', gap: 6,
                    fontFamily: MONO, fontSize: 10, color: WW.muted, marginTop: 3, letterSpacing: 0.3,
                  }}>
                    <span>{s.dist}</span>
                    <span>·</span>
                    <span style={{ color: s.status === 'low' ? WW.primary : WW.sale, fontWeight: 700 }}>
                      {s.stock}
                    </span>
                  </div>
                </div>
                <div style={{
                  fontFamily: SANS, fontSize: 11, fontWeight: 600,
                  color: s.status === 'active' ? WW.primary : WW.inkSoft,
                  textAlign: 'right',
                }}>{s.time}</div>
              </div>
            ))}
          </div>
        </LiquidGlass>
      </div>
    </WWPhone>
  );
}

// ── 4. Add-to-cart confirmation (toast-like small sheet) ─────
function Sheet_WWCart() {
  return (
    <WWPhone>
      <WWUnderlay dim={false} />
      <div style={{
        position: 'absolute', left: 10, right: 10, bottom: 100, zIndex: 200,
      }}>
        <LiquidGlass dark={false} radius={28} intensity={1.3}>
          <div style={{ padding: '12px 18px 18px' }}>
            <Grabber />
            <div style={{ display: 'flex', alignItems: 'center', gap: 12, marginBottom: 14 }}>
              <div style={{
                width: 32, height: 32, borderRadius: 16,
                background: WW.sale, color: '#fff',
                display: 'flex', alignItems: 'center', justifyContent: 'center',
              }}>
                <svg width="16" height="16" viewBox="0 0 24 24" fill="none"
                  stroke="currentColor" strokeWidth="3" strokeLinecap="round" strokeLinejoin="round">
                  <path d="m5 12 5 5 9-9" />
                </svg>
              </div>
              <div style={{ flex: 1 }}>
                <div style={{ fontFamily: SERIF, fontSize: 17, fontWeight: 700, color: WW.ink, lineHeight: 1 }}>
                  Added to cart
                </div>
                <div style={{ fontFamily: MONO, fontSize: 10, color: WW.muted, marginTop: 3, letterSpacing: 0.3 }}>
                  3 ITEMS · $1,517 SUBTOTAL
                </div>
              </div>
            </div>

            {/* Item row */}
            <div style={{
              display: 'flex', gap: 12, padding: 10, borderRadius: 12,
              background: 'rgba(255,255,255,0.5)',
              border: '1px solid rgba(30,20,15,0.06)', marginBottom: 14,
            }}>
              <ProductArt kind="drill" style={{ width: 60, aspectRatio: '1/1', borderRadius: 8, flexShrink: 0 }} />
              <div style={{ flex: 1, minWidth: 0 }}>
                <div style={{ fontFamily: SANS, fontSize: 13, fontWeight: 600, color: WW.ink, lineHeight: 1.2 }}>
                  20V Cordless Drill Kit
                </div>
                <div style={{
                  display: 'flex', alignItems: 'baseline', gap: 6, marginTop: 4,
                }}>
                  <div style={{ fontFamily: SERIF, fontSize: 15, fontWeight: 800, color: WW.primary }}>$129</div>
                  <div style={{ fontFamily: SANS, fontSize: 11, color: WW.muted, textDecoration: 'line-through' }}>$189</div>
                </div>
                <div style={{
                  display: 'inline-flex', alignItems: 'center', gap: 4, marginTop: 6,
                  padding: '3px 8px', borderRadius: 8,
                  background: 'rgba(61,107,63,0.12)', color: WW.sale,
                  fontFamily: MONO, fontSize: 9, fontWeight: 700, letterSpacing: 0.5,
                }}>
                  <WWIcon name="box" size={11} color={WW.sale} />
                  PICKUP IN 20 MIN
                </div>
              </div>
              <div style={{
                display: 'flex', alignItems: 'center', gap: 8,
                padding: '4px 8px', borderRadius: 8,
                background: 'rgba(30,20,15,0.05)', alignSelf: 'center',
                fontFamily: SANS, fontSize: 13, fontWeight: 700, color: WW.ink,
              }}>− 1 +</div>
            </div>

            {/* CTAs */}
            <div style={{ display: 'flex', gap: 8 }}>
              <button style={{
                flex: 1, padding: '12px', borderRadius: 14, border: `1.5px solid ${WW.ink}`,
                background: 'transparent', color: WW.ink, cursor: 'pointer',
                fontFamily: SANS, fontSize: 13, fontWeight: 700,
              }}>Keep shopping</button>
              <button style={{
                flex: 1.2, padding: '12px', borderRadius: 14, border: 'none',
                background: WW.primary, color: '#fff', cursor: 'pointer',
                fontFamily: SANS, fontSize: 13, fontWeight: 700,
                boxShadow: `0 6px 16px ${WW.primaryGlow}`,
              }}>Checkout</button>
            </div>
          </div>
        </LiquidGlass>
      </div>
    </WWPhone>
  );
}

Object.assign(window, { WWPhone, Sheet_WWProduct, Sheet_WWFilters, Sheet_WWStore, Sheet_WWCart });
