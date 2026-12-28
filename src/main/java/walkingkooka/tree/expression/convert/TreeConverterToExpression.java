/*
 * Copyright 2020 Miroslav Pokorny (github.com/mP1)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 *
 */

package walkingkooka.tree.expression.convert;

import walkingkooka.Cast;
import walkingkooka.Either;
import walkingkooka.convert.Converter;
import walkingkooka.tree.expression.Expression;
import walkingkooka.tree.expression.HasExpression;

import java.util.Objects;

/**
 * A {@link Converter} that returns an {@link walkingkooka.tree.expression.Expression} from {@link walkingkooka.tree.expression.HasExpression} instances.
 */
final class TreeConverterToExpression<C extends TreeConverterContext> extends TreeConverter<C> {

    /**
     * Type safe instance getter
     */
    static <C extends TreeConverterContext> TreeConverterToExpression<C> instance() {
        return Cast.to(INSTANCE);
    }

    /**
     * Singleton
     */
    private final static TreeConverterToExpression<?> INSTANCE = new TreeConverterToExpression<>();

    private TreeConverterToExpression() {
        super();
    }

    @Override
    public boolean canConvert(final Object value,
                              final Class<?> type,
                              final C context) {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(context, "context");

        return value instanceof HasExpression &&
            Expression.class == type;
    }

    @Override
    public <T> Either<T, String> doConvert(final Object value,
                                           final Class<T> type,
                                           final C context) {
        final Expression expression = ((HasExpression) value)
            .expression()
            .orElse(null);
        return null != expression ?
            this.successfulConversion(
                expression,
                type
            ) :
            this.failConversion(
                value,
                type
            );
    }

    // Object...........................................................................................................

    @Override
    public String toString() {
        return "to " + Expression.class.getSimpleName();
    }
}
